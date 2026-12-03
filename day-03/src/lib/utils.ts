/**
 * Utility class for non-specific methods.
 */
import type { Coordinate } from './types.ts';

/**
 * Hash a coordinate into a unique number for set lookups.
 * @param coordinate The coordinate to hash
 */
export function hashCoord(coordinate: Coordinate): number {
  return coordinate.x * 17 + coordinate.y * 37000;
}

/**
 * Generate a set of hash values which represents defined coordinates in a grid.
 * @param coordinates The list of coordinates to hash into a set
 */
export function generateHashSet(coordinates: Coordinate[]): Set<number> {
  return new Set<number>(coordinates.map(hashCoord));
}
