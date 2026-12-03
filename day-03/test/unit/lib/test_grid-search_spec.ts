import { expect } from 'chai';
import { describe, it } from 'mocha';

import {
  discoverAllSquaresInGrid,
  discoverSquaresFromPoint,
} from '../../../src/lib/grid-search.ts';
import type { Coordinate, SquareSet } from '../../../src/lib/types.ts';
import { generateHashSet } from '../../../src/lib/utils.ts';

describe('The grid search functionality', () => {
  describe('Discovering squares from a single point in non-rotated mode', () => {
    it('Should return one discovered square in known grid from top-left square', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 4 },
        { x: 4, y: 4 },
      ];
      const startingLoc = { x: 0, y: 0 };
      const rotateMode = false;
      const expectedSquares = [
        {
          tl: { x: 0, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 0, y: 4 },
          br: { x: 4, y: 4 },
        },
      ];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });

    it('Should not return any discovered squares for rectangles', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 2, y: 0 },
        { x: 0, y: 4 },
        { x: 2, y: 4 },
      ];
      const startingLoc = { x: 0, y: 0 };
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });

    it('Should return nothing for an already registered square', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 4 },
        { x: 4, y: 4 },
      ];
      const startingLoc = { x: 4, y: 0 };
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });

    it('Should only return squares to the bottom right', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 2, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 2 },
        { x: 2, y: 2 },
        { x: 4, y: 2 },
        { x: 0, y: 4 },
        { x: 2, y: 4 },
        { x: 4, y: 4 },
      ];
      const startingLoc = { x: 2, y: 2 };
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [
        {
          tl: { x: 2, y: 2 },
          tr: { x: 4, y: 2 },
          bl: { x: 2, y: 4 },
          br: { x: 4, y: 4 },
        },
      ];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });

    it('Should return multiple squares to the bottom right', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 2, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 2 },
        { x: 2, y: 2 },
        { x: 4, y: 2 },
        { x: 0, y: 4 },
        { x: 2, y: 4 },
        { x: 4, y: 4 },
      ];
      const startingLoc = { x: 0, y: 0 };
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [
        {
          tl: { x: 0, y: 0 },
          tr: { x: 2, y: 0 },
          bl: { x: 0, y: 2 },
          br: { x: 2, y: 2 },
        },
        {
          tl: { x: 0, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 0, y: 4 },
          br: { x: 4, y: 4 },
        },
      ];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });
  });

  describe('Discovering squares from a single point in rotated mode', () => {
    it('Should discover a single rotated square where one is provided', () => {
      const providedGrid = [
        { x: 2, y: 0 },
        { x: 0, y: 2 },
        { x: 4, y: 2 },
        { x: 2, y: 4 },
      ];
      const startingLoc = { x: 2, y: 0 };
      const rotateMode = true;
      const expectedSquares = [
        {
          tl: { x: 2, y: 0 },
          tr: { x: 4, y: 2 },
          bl: { x: 0, y: 2 },
          br: { x: 2, y: 4 },
        },
      ];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });

    it('Should discover multiple squares which are aligned and rotated in the same grid', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 2, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 2 },
        { x: 2, y: 2 },
        { x: 4, y: 2 },
        { x: 0, y: 4 },
        { x: 2, y: 4 },
        { x: 4, y: 4 },
      ];
      const startingLoc = { x: 2, y: 0 };
      const rotateMode = true;
      const expectedSquares: SquareSet[] = [
        {
          tl: { x: 2, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 2, y: 2 },
          br: { x: 4, y: 2 },
        },
        {
          tl: { x: 2, y: 0 },
          tr: { x: 4, y: 2 },
          bl: { x: 0, y: 2 },
          br: { x: 2, y: 4 },
        },
      ];

      const returned = discoverSquaresFromPoint(
        startingLoc,
        providedGrid,
        generateHashSet(providedGrid),
        rotateMode,
      );

      expect(returned).to.deep.equal(expectedSquares);
    });
  });

  describe('Discovering all squares within a grid', () => {
    it('Should find no squares in an empty grid', () => {
      const providedGrid: Coordinate[] = [];
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [];

      const returnedSquares = discoverAllSquaresInGrid(
        providedGrid,
        rotateMode,
      );

      expect(returnedSquares).to.deep.equal(expectedSquares);
    });

    it('Should find a simple square in a grid', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 4 },
        { x: 4, y: 4 },
      ];
      const rotateMode = false;
      const expectedSquares = [
        {
          tl: { x: 0, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 0, y: 4 },
          br: { x: 4, y: 4 },
        },
      ];

      const returnedSquares = discoverAllSquaresInGrid(
        providedGrid,
        rotateMode,
      );

      expect(returnedSquares).to.deep.equal(expectedSquares);
    });

    it('Should should find five squares in a recursive square grid', () => {
      const providedGrid = [
        { x: 0, y: 0 },
        { x: 2, y: 0 },
        { x: 4, y: 0 },
        { x: 0, y: 2 },
        { x: 2, y: 2 },
        { x: 4, y: 2 },
        { x: 0, y: 4 },
        { x: 2, y: 4 },
        { x: 4, y: 4 },
      ];
      const rotateMode = false;
      const expectedSquares: SquareSet[] = [
        {
          tl: { x: 0, y: 0 },
          tr: { x: 2, y: 0 },
          bl: { x: 0, y: 2 },
          br: { x: 2, y: 2 },
        },
        {
          tl: { x: 0, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 0, y: 4 },
          br: { x: 4, y: 4 },
        },
        {
          tl: { x: 2, y: 0 },
          tr: { x: 4, y: 0 },
          bl: { x: 2, y: 2 },
          br: { x: 4, y: 2 },
        },
        {
          tl: { x: 0, y: 2 },
          tr: { x: 2, y: 2 },
          bl: { x: 0, y: 4 },
          br: { x: 2, y: 4 },
        },
        {
          tl: { x: 2, y: 2 },
          tr: { x: 4, y: 2 },
          bl: { x: 2, y: 4 },
          br: { x: 4, y: 4 },
        },
      ];

      const returned = discoverAllSquaresInGrid(providedGrid, rotateMode);

      expect(returned).to.deep.equal(expectedSquares);
    });
  });
});
