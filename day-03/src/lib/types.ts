/**
 * A collection of types we are using or expecting within our puzzle input or workflow.
 */

/** Representation of a grid co-ordinate */
export type Coordinate = {
  x: number;
  y: number;
};

/** Naming convention to describe a journey */
export type Vector = Coordinate;

/** Collection of coordinates which make a square together */
export type SquareSet = {
  tl: Coordinate;
  tr: Coordinate;
  bl: Coordinate;
  br: Coordinate;
};
