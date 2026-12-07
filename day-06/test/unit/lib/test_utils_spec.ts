import { use as chaiUse, expect } from 'chai';
import deepEqualInAnyOrder from 'deep-equal-in-any-order';
import { describe, it } from 'mocha';

chaiUse(deepEqualInAnyOrder);

import type {
  GraphNode,
  GraphNodeCoords,
  GraphNodeMap,
} from '../../../src/lib/types.ts';
import {
  collectWallNodes,
  discoverTopLeftWalls,
  getInitialNodes,
  translateInputsToConnections,
} from '../../../src/lib/utils.ts';

describe('The utility file functionality', () => {
  describe('Translating puzzle input into objects for computation', () => {
    it('Should infer nodes where connections exist', () => {
      const inputLines = ['1-2'];
      const expectedNodeMap: GraphNodeMap = new Map<number, GraphNode>([
        [1, { node: 1, connections: [2] }],
        [2, { node: 2, connections: [1] }],
      ]);

      const returnedNodeMap = translateInputsToConnections(inputLines);

      expect(returnedNodeMap).to.deep.equal(expectedNodeMap);
    });

    it('Should infer multiple nodes where multiple inline connections exist', () => {
      const inputLines = ['1-2,3'];
      const expectedNodeMap: GraphNodeMap = new Map<number, GraphNode>([
        [1, { node: 1, connections: [2, 3] }],
        [2, { node: 2, connections: [1] }],
        [3, { node: 3, connections: [1] }],
      ]);

      const returnedNodeMap = translateInputsToConnections(inputLines);

      expect(returnedNodeMap).to.deep.equal(expectedNodeMap);
    });

    it('Should iterate over multiple input lines to build up a graph', () => {
      const inputLines = ['1-2,3', '5-4,6', '4-3', '6-3'];
      const expectedNodeMap: GraphNodeMap = new Map<number, GraphNode>([
        [1, { node: 1, connections: [2, 3] }],
        [2, { node: 2, connections: [1] }],
        [3, { node: 3, connections: [1, 4, 6] }],
        [4, { node: 4, connections: [5, 3] }],
        [5, { node: 5, connections: [4, 6] }],
        [6, { node: 6, connections: [5, 3] }],
      ]);

      const returnedNodeMap = translateInputsToConnections(inputLines);

      expect(returnedNodeMap).to.deep.equal(expectedNodeMap);
    });
  });

  describe('calculating the initial starting node set', () => {
    it('Should return the four corner nodes in a grid', () => {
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
      const expectedNodes = [
        { node: 1, connections: [2, 4] },
        { node: 3, connections: [2, 6] },
        { node: 7, connections: [4, 8] },
        { node: 9, connections: [6, 8] },
      ];

      const initialNodes = getInitialNodes(inputGraph);

      expect(initialNodes).to.deep.equal(expectedNodes);
    });
  });

  describe('Collecting wall nodes from a grid', () => {
    it('Should return four distinct lists for the four walls', () => {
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
      const expectedWalls = [
        [1, 2, 3],
        [1, 4, 7],
        [3, 6, 9],
        [7, 8, 9],
      ];

      const collectedWalls = collectWallNodes(inputGraph);

      expect(collectedWalls).to.have.deep.equalInAnyOrder(expectedWalls);
    });

    it('Should return four distinct lists for extended walls', () => {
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
      const expectedWalls = [
        [1, 2, 3, 4, 5],
        [1, 6, 11],
        [5, 10, 15],
        [11, 12, 13, 14, 15],
      ];

      const collectedWalls = collectWallNodes(inputGraph);

      expect(collectedWalls).to.have.deep.equalInAnyOrder(expectedWalls);
    });
  });

  describe('Discovering the top left wall within a grid', () => {
    it('Should be able to discover the top left wall when it exists in a square', () => {
      const knownCoordinates: GraphNodeCoords = [
        { node: 1, coordinates: [11, 20] },
        { node: 2, coordinates: [10, 22] },
        { node: 3, coordinates: [12, 20] },
      ];
      const wallDistances = new Map<number, number[]>([
        [1, [0, 1, 2, 1]],
        [2, [2, 0, 0, 2]],
        [3, [0, 2, 2, 0]],
      ]);
      const expectedWalls = [1, 0];

      const discoveredWalls = discoverTopLeftWalls(
        knownCoordinates,
        wallDistances,
      );

      expect(discoveredWalls).to.have.deep.equalInAnyOrder(expectedWalls);
    });
  });
});
