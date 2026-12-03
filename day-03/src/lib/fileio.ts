/**
 * A collection of functions to explore importing and exporting files from the file system.
 * May also include the basic translations for puzzle inputs.
 */
import * as fs from 'node:fs';

import type { Coordinate } from './types.js';

/**
 * Read a file from the file system and import all of its contents as recognised numbers.
 *
 * @param fileName The file to read from
 * @return A set of coordinates which are picked up from the puzzle input
 */
export function exportCoordinatesFromFile(fileName: string): Coordinate[] {
  const coordinateList: Coordinate[] = [];

  // Do a generic file walk to figure out the 0-indexed coordinates
  let tmpY = 0;
  const file = fs.readFileSync(fileName).toString('utf-8');
  file.split('\n').forEach((line) => {
    if (/^[.#]+$/.test(line)) {
      for (let tmpX = 0; tmpX < line.length; ++tmpX) {
        if (line[tmpX] === '#') {
          coordinateList.push({ x: tmpX, y: tmpY });
        }
      }
    }
    tmpY += 1;
  });

  return coordinateList;
}
