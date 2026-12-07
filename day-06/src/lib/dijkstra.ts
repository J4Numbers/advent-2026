import { Logger } from './logger.ts';
import type {
  DijkstraDistances,
  GraphNode,
  GraphNodeCoords,
  GraphNodeMap,
} from './types.ts';
import {
  collectWallNodes,
  discoverTopLeftWalls,
  getInitialNodes,
} from './utils.ts';

export function findNextNode(
  unvisitedNodes: number[],
  ongoingDijkstra: DijkstraDistances,
): number {
  let lowest = Number.MAX_VALUE;
  let nextNode = -1;

  unvisitedNodes.forEach((nodeId) => {
    if (ongoingDijkstra.get(nodeId) < lowest) {
      lowest = ongoingDijkstra.get(nodeId);
      nextNode = nodeId;
    }
  });

  return nextNode;
}

export function runDijkstra(
  startNode: number,
  nodeMap: GraphNodeMap,
): DijkstraDistances {
  const log = Logger.Instance();
  let unvisitedNodes: number[] = [startNode];
  const dijkstraMap = new Map<number, number>([[startNode, 0]]);

  log.debugLine(`Running Dijkstra starting from node ${startNode}`);

  while (unvisitedNodes.length > 0) {
    const nextNode = nodeMap.get(
      findNextNode(unvisitedNodes, dijkstraMap),
    ) as GraphNode;
    const currentJourney = dijkstraMap.get(nextNode.node) as number;

    nextNode.connections.forEach((conn) => {
      if (dijkstraMap.has(conn)) {
        if (dijkstraMap.get(conn) > currentJourney + 1) {
          dijkstraMap.set(conn, currentJourney + 1);
        }
      } else {
        dijkstraMap.set(conn, currentJourney + 1);
        unvisitedNodes.push(conn);
      }
    });

    unvisitedNodes = unvisitedNodes.filter(
      (nodeId) => nodeId !== nextNode.node,
    );
  }

  return dijkstraMap;
}

export function lookupCentreNode(nodeMap: GraphNodeMap): GraphNode {
  const log = Logger.Instance();
  const cornerNodes = getInitialNodes(nodeMap);

  log.debugLine(
    `Discovered initial nodes of ${cornerNodes} to start the search from`,
  );

  const graphs = cornerNodes.map((cornerNode) =>
    runDijkstra(cornerNode.node, nodeMap),
  );

  const discoveredDistances = new Map(graphs[0]);
  // For each of the discovered graphs...
  for (let i = 1; i < graphs.length; ++i) {
    // Iterate through the remaining common distances we have
    discoveredDistances.entries().forEach(([nodeId, dist]) => {
      // If the distance in the other graphs does not match the home graph
      log.debugLine(
        `For node ${nodeId} - comparing ${graphs[i]?.get(nodeId)} against ${dist}`,
      );
      if (graphs[i]?.get(nodeId) !== dist) {
        log.debugLine(`Removing node ${nodeId} from common graph...`);
        // Remove the node from our home graph
        discoveredDistances.delete(nodeId);
      }
    });
  }

  const centreCandidates = [...discoveredDistances.keys()];
  if (centreCandidates.length > 1) {
    log.logLine(
      `${centreCandidates.length} possible centres found - ${centreCandidates}`,
    );
  }
  return nodeMap.get(centreCandidates[0]);
}

export function calculateCoordinates(
  nodeMap: GraphNodeMap,
  knownCoords: GraphNodeCoords[],
  nodeToSeek: number,
): GraphNodeCoords {
  const log = Logger.Instance();
  const dijkstraMap = new Map<number, DijkstraDistances>();
  const wallNodes = collectWallNodes(nodeMap);
  knownCoords.forEach((coord) => {
    dijkstraMap.set(coord.node, runDijkstra(coord.node, nodeMap));
  });
  dijkstraMap.set(nodeToSeek, runDijkstra(nodeToSeek, nodeMap));
  const wallDistances = new Map<number, number[]>();

  knownCoords.forEach((coord) => {
    const localDistances = [];
    for (let i = 0; i < wallNodes.length; ++i) {
      const shortestDistanceToWall = Math.min(
        ...wallNodes[i].map((nodeId) =>
          dijkstraMap.get(coord.node)?.get(nodeId),
        ),
      );
      log.debugLine(
        `Node ${coord.node} (${JSON.stringify(coord.coordinates)}) :: Shortest distance to wall ${i} was ${shortestDistanceToWall}`,
      );
      localDistances.push(shortestDistanceToWall);
    }
    wallDistances.set(coord.node, localDistances);
  });

  const seekDistances = [];
  for (let i = 0; i < wallNodes.length; ++i) {
    const shortestDistanceToWall = Math.min(
      ...wallNodes[i].map((nodeId) => dijkstraMap.get(nodeToSeek)?.get(nodeId)),
    );
    log.debugLine(
      `Node ${nodeToSeek} :: Shortest distance to wall ${i} was ${shortestDistanceToWall}`,
    );
    seekDistances.push(shortestDistanceToWall);
  }
  wallDistances.set(nodeToSeek, seekDistances);

  const [leftWall, topWall] = discoverTopLeftWalls(knownCoords, wallDistances);
  const leftX =
    knownCoords[0]?.coordinates[0] -
    wallDistances.get(knownCoords[0]?.node)[leftWall];
  const topY =
    knownCoords[0]?.coordinates[1] -
    wallDistances.get(knownCoords[0]?.node)[topWall];

  return {
    node: nodeToSeek,
    coordinates: [
      leftX + wallDistances.get(nodeToSeek)[leftWall],
      topY + wallDistances.get(nodeToSeek)[topWall],
    ],
  };
}
