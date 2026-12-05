/**
 * A collection of functions to explore importing and exporting files from the file system.
 * May also include the basic translations for puzzle inputs.
 */
import * as fs from 'node:fs';

import type { Coordinate } from './types.js';

/**
 * Read a file from the file system and import all of its contents as individual lines.
 *
 * @param fileName The file to read from
 * @return A list of lines which have been read from the file
 */
export function exportLinesFromFile(fileName: string): string[] {
  const _coordinateList: Coordinate[] = [];

  const file = fs.readFileSync(fileName).toString('utf-8');
  return file.split('\n').filter((line) => line.length > 0);
}
