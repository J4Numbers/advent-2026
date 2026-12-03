import type { Coordinate } from './types.ts';

export function hashCoord(coordinate: Coordinate): number {
  return coordinate.x * 17 + coordinate.y * 37000;
}

export function generateHashSet(coordinates: Coordinate[]): Set<number> {
  return new Set<number>(coordinates.map(hashCoord));
}
