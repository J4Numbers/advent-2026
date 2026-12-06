import { expect } from 'chai';
import { describe, it } from 'mocha';

import type { GraphNode, GraphNodeMap } from '../../../src/lib/types.ts';
import { translateInputsToConnections } from '../../../src/lib/utils.ts';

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
});
