import { expect } from 'chai';
import { describe, it } from 'mocha';

import {
  countIdentifiers,
  multiplyBottomNumbers,
  multiplyTopNumbers,
} from '../../../src/lib/counters.ts';
import type {
  Identifier,
  IdentifierOccurrenceMap,
  OrderedIdentifierOccurrences,
} from '../../../src/lib/types.ts';

describe('The counter functionality', () => {
  describe('The count identifiers function', () => {
    it('Should return a map of the values found and how many times they occur', () => {
      const providedList = [1, 1, 1, 2, 2, 3];
      const expectedOut: OrderedIdentifierOccurrences = [
        ['1', 3],
        ['2', 2],
        ['3', 1],
      ];

      const returned = countIdentifiers(providedList);

      expect(returned).to.deep.equal(expectedOut);
    });

    it('Should return nothing for an empty list', () => {
      const providedList: Identifier[] = [];
      const expectedOut: IdentifierOccurrenceMap = [];

      const returned = countIdentifiers(providedList);

      expect(returned).to.deep.equal(expectedOut);
    });
  });

  describe('The multiply top numbers function', () => {
    it('Should return the multiplied values of the top three occurring identifiers', () => {
      const providedMap: OrderedIdentifierOccurrences = [
        ['1', 3],
        ['2', 2],
        ['3', 1],
      ];
      const expectedValue = 6;

      const returned = multiplyTopNumbers(providedMap, 3);

      expect(returned).to.deep.equal(expectedValue);
    });

    it('Should return the multiplied values of the top three occurring identifiers excluding overflow', () => {
      const providedMap: OrderedIdentifierOccurrences = [
        ['5', 5],
        ['4', 4],
        ['3', 3],
        ['2', 2],
        ['1', 1],
      ];
      const expectedValue = 60;

      const returned = multiplyTopNumbers(providedMap, 3);

      expect(returned).to.deep.equal(expectedValue);
    });
  });

  describe('The multiply bottom numbers function', () => {
    it('Should return the multiplied values of the bottom three occurring identifiers', () => {
      const providedMap: OrderedIdentifierOccurrences = [
        ['1', 3],
        ['2', 2],
        ['3', 1],
      ];
      const expectedValue = 6;

      const returned = multiplyBottomNumbers(providedMap, 3);

      expect(returned).to.deep.equal(expectedValue);
    });

    it('Should return the multiplied values of the bottom three occurring identifiers excluding overflow', () => {
      const providedMap: OrderedIdentifierOccurrences = [
        ['5', 5],
        ['4', 4],
        ['3', 3],
        ['2', 2],
        ['1', 1],
      ];
      const expectedValue = 6;

      const returned = multiplyBottomNumbers(providedMap, 3);

      expect(returned).to.deep.equal(expectedValue);
    });
  });
});
