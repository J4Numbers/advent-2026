/**
 * Class for the puzzle actions which are specific to this solution. Mainly contains a grid
 * searcher.
 */
import { Logger } from './logger.ts';
import type { Coordinate, SquareSet } from './types.ts';
import { generateHashSet, hashCoord } from './utils.ts';

export function discoverSquaresFromPoint(
  startingPoint: Coordinate,
  coordinates: Coordinate[],
  hashedCoords: Set<number>,
  rotate: boolean,
): SquareSet[] {
  const discoveredSquares: SquareSet[] = [];
  const log = Logger.Instance();

  // Filter to only coordinates which are on the same horizontal row but are further along
  // than the current point
  const possibleLengths = coordinates
    .filter((c) => c.y === startingPoint.y && c.x > startingPoint.x)
    .map((c) => c.x - startingPoint.x);

  possibleLengths.forEach((len) => {
    log.debugLine(
      `Exploring possible square of length ${len} starting from position ${JSON.stringify(startingPoint)}`,
    );
    const tl: Coordinate = startingPoint;
    const tr: Coordinate = { x: startingPoint.x + len, y: startingPoint.y };
    const bl: Coordinate = { x: startingPoint.x, y: startingPoint.y + len };
    const br: Coordinate = {
      x: startingPoint.x + len,
      y: startingPoint.y + len,
    };
    // if (hashedCoords.has(hashCoord(bl)) && hashedCoords.has(hashCoord(br))) {
    if (hashedCoords.has(hashCoord(bl)) && hashedCoords.has(hashCoord(br))) {
      log.debugLine(
        `Discovered square of length ${len} starting from position ${JSON.stringify(startingPoint)}`,
      );
      discoveredSquares.push({ tl, tr, bl, br });
    }
  });
  return discoveredSquares;
}

export function discoverAllSquaresInGrid(
  coordinates: Coordinate[],
  rotate: boolean,
): SquareSet[] {
  const discoveredSquares: SquareSet[] = [];

  const hashedCoordinates = generateHashSet(coordinates);
  coordinates.forEach((c) => {
    discoveredSquares.push(
      ...discoverSquaresFromPoint(c, coordinates, hashedCoordinates, rotate),
    );
  });

  return discoveredSquares;
}
