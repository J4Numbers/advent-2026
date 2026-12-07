import { expect } from 'chai';
import { describe, it } from 'mocha';
import {
  calculateCoordinates,
  findNextNode,
  lookupCentreNode,
  runDijkstra,
} from '../../../src/lib/dijkstra.ts';
import type {
  DijkstraDistances,
  GraphNodeCoords,
  GraphNodeMap,
} from '../../../src/lib/types.ts';

describe('The dijkstra algorithm puzzle solver', () => {
  describe('Looking up the next node to run from', () => {
    it('Should start from the lowest distance in the unseen node list', () => {
      const unseenNodes = [1, 2, 3, 4];
      const distMap = new Map([
        [1, 3],
        [2, 4],
        [3, 3],
        [4, 2],
        [5, 1],
        [6, 0],
      ]);
      const expectedNodeId = 4;

      const discoveredNextNode = findNextNode(unseenNodes, distMap);

      expect(discoveredNextNode).to.equal(expectedNodeId);
    });

    it('Should choose between two nodes if they share the lowest distance', () => {
      const unseenNodes = [1, 2, 3, 4];
      const distMap = new Map([
        [1, 2],
        [2, 4],
        [3, 3],
        [4, 2],
        [5, 1],
        [6, 0],
      ]);
      const expectedNodes = [1, 4];

      const discoveredNextNode = findNextNode(unseenNodes, distMap);

      expect(discoveredNextNode).to.be.oneOf(expectedNodes);
    });
  });

  describe('Running Dijkstra on a graph', () => {
    it('Should scan a simple graph and return the shortest distance from the start node', () => {
      const inputGraph: GraphNodeMap = new Map([
        [1, { node: 1, connections: [2, 3] }],
        [2, { node: 2, connections: [1, 4] }],
        [3, { node: 3, connections: [1, 4] }],
        [4, { node: 4, connections: [2, 3] }],
      ]);
      const expectedDistances: DijkstraDistances = new Map([
        [1, 0],
        [2, 1],
        [3, 1],
        [4, 2],
      ]);

      const discoveredDistances = runDijkstra(1, inputGraph);

      expect(discoveredDistances).to.deep.equal(expectedDistances);
    });

    it('Should scan a graph with missing connections to give the shortest route to all corners', () => {
      const inputGraph: GraphNodeMap = new Map([
        [1, { node: 1, connections: [2, 4] }],
        [2, { node: 2, connections: [3, 5] }],
        [3, { node: 3, connections: [2] }],
        [4, { node: 4, connections: [1, 7] }],
        [5, { node: 5, connections: [2, 6, 8] }],
        [6, { node: 6, connections: [5, 9] }],
        [7, { node: 7, connections: [4] }],
        [8, { node: 8, connections: [5, 9] }],
        [9, { node: 9, connections: [6, 8] }],
      ]);
      const expectedDistances: DijkstraDistances = new Map([
        [1, 0],
        [2, 1],
        [3, 2],
        [4, 1],
        [5, 2],
        [6, 3],
        [7, 2],
        [8, 3],
        [9, 4],
      ]);

      const discoveredDistances = runDijkstra(1, inputGraph);

      expect(discoveredDistances).to.deep.equal(expectedDistances);
    });
  });

  describe('Looking up the centre node', () => {
    it('Should return the centre node in a grid where a centre node exists', () => {
      const inputGraph: GraphNodeMap = new Map([
        [1, { node: 1, connections: [2, 4] }],
        [2, { node: 2, connections: [1, 3, 5] }],
        [3, { node: 3, connections: [2, 6] }],
        [4, { node: 4, connections: [1, 5, 7] }],
        [5, { node: 5, connections: [2, 4, 6, 8] }],
        [6, { node: 6, connections: [3, 5, 9] }],
        [7, { node: 7, connections: [4, 8] }],
        [8, { node: 8, connections: [7, 5, 9] }],
        [9, { node: 9, connections: [6, 8] }],
      ]);
      const expectedNode = { node: 5, connections: [2, 4, 6, 8] };

      const discoveredNode = lookupCentreNode(inputGraph);

      expect(discoveredNode).to.deep.equal(expectedNode);
    });

    it('Should return the centre node in a stretched grid where a centre node exists', () => {
      const inputGraph: GraphNodeMap = new Map([
        [1, { node: 1, connections: [2, 6] }],
        [2, { node: 2, connections: [1, 7, 3] }],
        [3, { node: 3, connections: [2, 8, 4] }],
        [4, { node: 4, connections: [3, 9, 5] }],
        [5, { node: 5, connections: [4, 10] }],
        [6, { node: 6, connections: [1, 7, 11] }],
        [7, { node: 7, connections: [2, 5, 8, 12] }],
        [8, { node: 8, connections: [3, 7, 9, 13] }],
        [9, { node: 9, connections: [4, 8, 10, 14] }],
        [10, { node: 10, connections: [5, 9, 15] }],
        [11, { node: 11, connections: [6, 12] }],
        [12, { node: 12, connections: [7, 11, 13] }],
        [13, { node: 13, connections: [8, 12, 14] }],
        [14, { node: 14, connections: [9, 13, 15] }],
        [15, { node: 15, connections: [10, 14] }],
      ]);
      const expectedNode = { node: 8, connections: [3, 7, 9, 13] };

      const discoveredNode = lookupCentreNode(inputGraph);

      expect(discoveredNode).to.deep.equal(expectedNode);
    });
  });

  describe('Looking up coordinates of a given node', () => {
    it('Should return the coordinates of a given node on request', () => {
      const inputGraph: GraphNodeMap = new Map([
        [1, { node: 1, connections: [2, 4] }],
        [2, { node: 2, connections: [1, 3, 5] }],
        [3, { node: 3, connections: [2, 6] }],
        [4, { node: 4, connections: [1, 5, 7] }],
        [5, { node: 5, connections: [2, 4, 6, 8] }],
        [6, { node: 6, connections: [3, 5, 9] }],
        [7, { node: 7, connections: [4, 8] }],
        [8, { node: 8, connections: [7, 5, 9] }],
        [9, { node: 9, connections: [6, 8] }],
      ]);
      const knownCoordinates: GraphNodeCoords[] = [
        { node: 4, coordinates: [11, 20] },
        { node: 3, coordinates: [10, 22] },
        { node: 7, coordinates: [12, 20] },
      ];
      const seekNode = 9;
      const expectedCoordinates = { node: 9, coordinates: [12, 22] };

      const discoveredCoordinates = calculateCoordinates(
        inputGraph,
        knownCoordinates,
        seekNode,
      );

      expect(discoveredCoordinates).to.deep.equal(expectedCoordinates);
    });
  });
});
