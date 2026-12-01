/**
 * Class for the puzzle actions which are specific to this solution. Mainly contains a series
 * of counter worker functions.
 */
import { Logger } from './logger.ts';
import type {
  Identifier,
  IdentifierOccurrenceMap,
  OrderedIdentifierOccurrences,
} from './types.ts';

/**
 * Count all the discovered identifiers within a list to discover how often they occur. Once this
 * list has been generated, sort it from the most occurring entry to the least occurring entry.
 *
 * @param identifierList A list of identifiers discovered in an input file
 * @return A sorted list of entries which maps an identifier to how many times it occurred - most
 * often first.
 */
export function countIdentifiers(
  identifierList: Identifier[],
): OrderedIdentifierOccurrences {
  const createdMap: IdentifierOccurrenceMap = {};

  identifierList.forEach((identifier) => {
    if (!Object.hasOwn(createdMap, identifier)) {
      createdMap[identifier] = 0;
    }
    // @ts-expect-error - Created in the previous step
    createdMap[identifier] += 1;
  });

  return Object.entries(createdMap).sort((a, b) => b[1] - a[1]);
}

/**
 * Multiply the top x numbers from a given list together according to how often they occurred
 * within an input file, where x is the provided slice count.
 *
 * @param occurrenceCounts An ordered list of identifiers mapped against how often they occurred
 * within an input file
 * @param sliceCount The number of identifiers to take from the top of the list and multiply
 * together
 * @return The multiplied value of the top 'sliceCount' items within the provided list
 */
export function multiplyTopNumbers(
  occurrenceCounts: OrderedIdentifierOccurrences,
  sliceCount: number,
): number {
  const log = Logger.Instance();
  const topEntries = occurrenceCounts.slice(0, sliceCount);
  topEntries.forEach((e) => {
    log.debugLine(`Discovered top entry ${e[0]} occurred ${e[1]} times`);
  });
  return topEntries.reduce(
    (ongoing, current) => ongoing * Number(current[0]),
    1,
  );
}

/**
 * Multiply the bottom x numbers from a given list together according to how often they occurred
 * within an input file, where x is the provided slice count.
 *
 * @param occurrenceCounts An ordered list of identifiers mapped against how often they occurred
 * within an input file
 * @param sliceCount The number of identifiers to take from the bottom of the list and multiply
 * together
 * @return The multiplied value of the bottom 'sliceCount' items within the provided list
 */
export function multiplyBottomNumbers(
  occurrenceCounts: OrderedIdentifierOccurrences,
  sliceCount: number,
): number {
  const log = Logger.Instance();
  const bottomEntries = occurrenceCounts.slice(-sliceCount);
  bottomEntries.forEach((e) => {
    log.debugLine(`Discovered bottom entry ${e[0]} occurred ${e[1]} times`);
  });
  return bottomEntries.reduce(
    (ongoing, current) => ongoing * Number(current[0]),
    1,
  );
}
