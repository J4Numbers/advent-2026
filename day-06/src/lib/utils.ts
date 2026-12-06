import type { GraphNode, GraphNodeMap } from './types.ts';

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
