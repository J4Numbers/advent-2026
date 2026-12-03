import { expect } from 'chai';
import { describe, it } from 'mocha';
import type { Coordinate } from '../../../src/lib/types.ts';
import { generateHashSet, hashCoord } from '../../../src/lib/utils.ts';

describe('The utility functions', () => {
  describe('Hashing', () => {
    it('Should return a good hash from a coordinate', () => {
      const coord: Coordinate = { x: 1, y: 1 };
      const expectedHash = 37017;

      const returnedHash = hashCoord(coord);

      expect(returnedHash).to.equal(expectedHash);
    });

    it('Should hash an empty list to an empty set', () => {
      const coordinateList: Coordinate[] = [];
      const expectedHashSet = new Set<number>();

      const returnedSet = generateHashSet(coordinateList);

      expect(returnedSet).to.deep.equal(expectedHashSet);
    });

    it('Should hash a list of coordinates into a good set', () => {
      const coordinateList: Coordinate[] = [
        { x: 0, y: 0 },
        { x: 1, y: 1 },
        { x: 2, y: 2 },
      ];
      const expectedHashSet = new Set<number>([0, 37017, 74034]);

      const returnedSet = generateHashSet(coordinateList);

      expect(returnedSet.size).to.equal(3);
      expect(returnedSet).to.deep.equal(expectedHashSet);
    });
  });
});
