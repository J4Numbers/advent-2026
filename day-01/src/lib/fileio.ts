/**
 * A collection of functions to explore importing and exporting files from the file system.
 * May also include the basic translations for puzzle inputs.
 */
import * as fs from 'node:fs';

import type { Identifier } from './types.js';

/**
 * Read a file from the file system and import all of its contents as recognised numbers.
 *
 * @param fileName The file to read from
 * @return A list of integers discovered on each new line within the provided file
 */
export function exportIdentifiersFromFile(fileName: string): Identifier[] {
  const numberList: Identifier[] = [];

  const file = fs.readFileSync(fileName).toString('utf-8');
  file.split('\n').forEach((line) => {
    if (/^\d+$/.test(line)) {
      numberList.push(+line);
    }
  });

  return numberList;
}
