/**
 * A collection of types we are using or expecting within our puzzle input or workflow.
 */

export type GraphNode = {
  node: number;
  connections: number[];
};

export type GraphNodeMap = Map<number, GraphNode>;

export type DijkstraDistances = Map<number, number>;

export type GraphNodeCoords = {
  node: number;
  coordinates: [number, number];
};
