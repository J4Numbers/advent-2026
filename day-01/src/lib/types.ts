/**
 * A collection of types we are using or expecting within our puzzle input or workflow.
 */

/** Puzzle safety for the type of data we're reading from the file */
export type Identifier = number;

/** Mapping type for identifiers against how often they occur within the input file */
export type IdentifierOccurrenceMap = {
  [key: Identifier]: number;
};

/** Ordered type extension of the occurrence map where the first occurs the most in the file */
export type OrderedIdentifierOccurrences = [string, number][];
