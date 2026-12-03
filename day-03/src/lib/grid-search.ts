/**
 * Class for the puzzle actions which are specific to this solution. Mainly contains a grid
 * searcher.
 */
import { Logger } from './logger.ts';
import type { Coordinate, SquareSet, Vector } from './types.ts';
import { generateHashSet, hashCoord } from './utils.ts';

/**
 * Do a point-in-space search for available squares from a given point in the grid, only
 * looking down and to the right for squares.
 *
 * @param startingPoint The starting point within the grid that we are searching from.
 * @param coordinates The list of all available coordinates with which to make a square.
 * @param hashedCoords A hashed set of the coordinates to allow easy lookups.
 * @param rotate Flag to define whether we should allow rotated squares.
 */
export function discoverSquaresFromPoint(
  startingPoint: Coordinate,
  coordinates: Coordinate[],
  hashedCoords: Set<number>,
  rotate: boolean,
): SquareSet[] {
  const discoveredSquares: SquareSet[] = [];
  const log = Logger.Instance();

  let possibleVectors: Vector[];
  if (rotate) {
    // If we allow for rotating, then first find out what the largest width of our search space
    // is to give us a termination condition.
    const furthestTree = coordinates.reduce(
      (ongoingMax, testCoord) => Math.max(ongoingMax, testCoord.x),
      -1,
    );

    possibleVectors = [];
    for (let i = startingPoint.x + 1; i <= furthestTree; ++i) {
      // From our current location, take one step further along the X axis and ask the following
      // question...
      possibleVectors.push(
        ...coordinates
          // Are there any coordinates which are in our new column and are either in line or further
          // below this current point
          .filter((c) => c.x === i && c.y >= startingPoint.y)
          .map((c) => ({ x: i - startingPoint.x, y: c.y - startingPoint.y })),
      );
    }
  } else {
    // Filter to only coordinates which are on the same horizontal row but are further along
    // than the current point
    possibleVectors = coordinates
      .filter((c) => c.y === startingPoint.y && c.x > startingPoint.x)
      .map((c) => ({ x: c.x - startingPoint.x, y: 0 }));
  }

  // Because of how we allow for rotated squares, we have generated a list of vectors to follow
  // from point to point on the square. This allows for identical behaviour once we know the
  // vector of the next point, as we just rotate that vector 90 degrees each time
  possibleVectors.forEach((v) => {
    const tl: Coordinate = startingPoint;
    const tr: Coordinate = { x: tl.x + v.x, y: tl.y + v.y };
    const br: Coordinate = { x: tr.x - v.y, y: tr.y + v.x };
    const bl: Coordinate = { x: br.x - v.x, y: br.y - v.y };
    log.debugLine(
      `Exploring possible square of length ${v.x + v.y} in square ${JSON.stringify(tl)}, ${JSON.stringify(tr)}, ${JSON.stringify(br)}, ${JSON.stringify(bl)}`,
    );

    // We already know that the top two coordinates exist, because we used them to generate a
    // prospective vector. Now we ask if the bottom coordinates exist in our hash set as a quick
    // lookup to confirm that the square is good.
    if (hashedCoords.has(hashCoord(bl)) && hashedCoords.has(hashCoord(br))) {
      log.debugLine(
        `Discovered square of length ${v.x + v.y} starting from position ${JSON.stringify(startingPoint)}`,
      );
      discoveredSquares.push({ tl, tr, bl, br });
    }
  });
  return discoveredSquares;
}

/**
 * Perform an iterative discovery of a provided coordinate grid to discover all defined
 * locations which make up a square.
 *
 * @param coordinates The list of coordinates which makes up our grid
 * @param rotate A flag on whether to also search for rotated squares
 */
export function discoverAllSquaresInGrid(
  coordinates: Coordinate[],
  rotate: boolean,
): SquareSet[] {
  const discoveredSquares: SquareSet[] = [];

  // Generate a hash set of all coordinates for immediate lookups
  const hashedCoordinates = generateHashSet(coordinates);
  coordinates.forEach((c) => {
    discoveredSquares.push(
      ...discoverSquaresFromPoint(c, coordinates, hashedCoordinates, rotate),
    );
  });

  return discoveredSquares;
}
