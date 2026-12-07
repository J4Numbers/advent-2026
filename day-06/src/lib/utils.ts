import { Logger } from './logger.ts';
import type { GraphNode, GraphNodeCoords, GraphNodeMap } from './types.ts';

export function translateInputsToConnections(
  inputLines: string[],
): GraphNodeMap {
  const lineRegex = /^([0-9]+)-([0-9,]+)$/;
  const nodeMap: GraphNodeMap = new Map<number, GraphNode>();

  inputLines.forEach((line) => {
    const matcher = line.match(lineRegex);
    if (matcher) {
      const nodeId = Number.parseInt(matcher[1], 10);
      if (!nodeMap.has(nodeId)) {
        nodeMap.set(nodeId, {
          node: nodeId,
          connections: [],
        });
      }
      if (matcher[2]) {
        const connectedNodes = matcher[2]
          .split(',')
          .map((connId) => Number.parseInt(connId, 10));
        connectedNodes.forEach((connId) => {
          nodeMap.get(nodeId).connections.push(connId);

          if (!nodeMap.has(connId)) {
            nodeMap.set(connId, {
              node: connId,
              connections: [],
            });
          }

          nodeMap.get(connId).connections.push(nodeId);
        });
      }
    }
  });

  return nodeMap;
}

export function translateArgsInputToCoordinates(
  argInputs: string[],
): GraphNodeCoords {
  const argRegex = /^([0-9]+),([0-9]+),([0-9]+)$/;
  const coords = [];
  argInputs.forEach((arg) => {
    const matcher = arg.match(argRegex);
    if (matcher) {
      coords.push({
        node: Number.parseInt(matcher[1], 10),
        coordinates: [
          Number.parseInt(matcher[2], 10),
          Number.parseInt(matcher[3], 10),
        ],
      });
    }
  });
  return coords;
}

export function getInitialNodes(nodeMap: GraphNodeMap): GraphNode[] {
  return [...nodeMap.values()].filter((node) => node.connections.length === 2);
}

export function collectWallNodes(nodeMap: GraphNodeMap): number[][] {
  const log = Logger.Instance();
  const ongoingWalls: number[][] = [];
  let wallNodes = [...nodeMap.values()].filter(
    (node) => node.connections.length === 3,
  );

  while (wallNodes.length > 0) {
    const currentWall = [];
    let wallNode = wallNodes.pop();
    const nodesToInspect = [wallNode.node];
    while (nodesToInspect.length > 0) {
      wallNode = nodeMap.get(nodesToInspect.pop());
      nodesToInspect.push(
        ...wallNode.connections.filter(
          (connId) =>
            nodeMap.get(connId)?.connections.length === 3 &&
            !currentWall.includes(connId) &&
            !nodesToInspect.includes(connId),
        ),
      );
      currentWall.push(
        ...wallNode.connections.filter(
          (connId) => nodeMap.get(connId)?.connections.length === 2,
        ),
      );
      currentWall.push(wallNode?.node);
    }
    wallNodes = wallNodes.filter((wNode) => !currentWall.includes(wNode.node));
    log.debugLine(
      `Adding wall of ${JSON.stringify(currentWall)} to ongoing list`,
    );
    ongoingWalls.push(currentWall);
  }
  return ongoingWalls;
}

export function discoverTopLeftWalls(
  knownCoords: GraphNodeCoords[],
  wallDistances: Map<number, number[]>,
): [number, number] {
  const log = Logger.Instance();
  const sortedByHorizontalCoords = knownCoords.toSorted(
    (a, b) => a.coordinates[0] - b.coordinates[0],
  );
  const sortedByVertCoords = knownCoords.toSorted(
    (a, b) => a.coordinates[1] - b.coordinates[1],
  );

  const wallIds = [
    [0, sortedByHorizontalCoords],
    [1, sortedByVertCoords],
  ].map(([coordIdx, sortedCoords]) => {
    log.debugLine(`Calculating wall differences for coord idx of ${coordIdx}`);
    let a: GraphNodeCoords;
    let b: GraphNodeCoords;
    outer: for (let i = 0; i <= sortedCoords.length; ++i) {
      for (let j = i + 1; j < sortedCoords.length; ++j) {
        a = sortedCoords[i];
        b = sortedCoords[j];
        log.debugLine(
          `Comparing absolute distances between ${JSON.stringify(a)} and ${JSON.stringify(b)}`,
        );
        log.debugLine(
          `${Math.abs(a.coordinates[1] - b.coordinates[1])} !== ${Math.abs(a.coordinates[0] - b.coordinates[0])} && ${a.coordinates[coordIdx] - b.coordinates[coordIdx]} !== 0`,
        );
        if (
          Math.abs(a?.coordinates[1] - b?.coordinates[1]) !==
            Math.abs(a?.coordinates[0] - b?.coordinates[0]) &&
          a.coordinates[coordIdx] - b.coordinates[coordIdx] !== 0
        ) {
          break outer;
        }
      }
    }
    log.debugLine(
      `Discovered sufficient difference between ${Math.abs(a?.coordinates[1] - b?.coordinates[1])} and ${Math.abs(a.coordinates[0] - b.coordinates[0])}`,
    );

    const wallA = wallDistances.get(a?.node);
    const wallB = wallDistances.get(b?.node);
    log.debugLine(
      `Comparing between nodes at ${JSON.stringify(a?.coordinates)} and ${JSON.stringify(b?.coordinates)}`,
    );
    let tlWallId = Number.MAX_VALUE;
    for (let wallId = 0; wallId < 4; ++wallId) {
      const distDiffToWall = Math.abs(wallA[wallId] - wallB[wallId]);
      const distDiffBetweenNodes = Math.abs(
        a?.coordinates[coordIdx] - b?.coordinates[coordIdx],
      );
      log.debugLine(
        `Difference in distance to wall ${wallId} was ${distDiffToWall}; compared to ${distDiffBetweenNodes} between nodes`,
      );
      if (distDiffToWall === distDiffBetweenNodes) {
        if (wallA[wallId] < wallB[wallId]) {
          tlWallId = wallId;
        }
      }
    }

    log.debugLine(`Discovered TOP/LEFT wall is ${tlWallId}`);
    return tlWallId;
  });

  return wallIds;
}
