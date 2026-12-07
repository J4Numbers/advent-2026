/**
 * Main functional class for the puzzle. Orchestrates other functions to provide the answer
 * and translates inputs from the user as required.
 */
import yargs from 'yargs';
import { hideBin } from 'yargs/helpers';

import { calculateCoordinates, lookupCentreNode } from './lib/dijkstra.ts';
import { exportLinesFromFile } from './lib/fileio.ts';
import { Logger } from './lib/logger.ts';
import {
  translateArgsInputToCoordinates,
  translateInputsToConnections,
} from './lib/utils.ts';

const argsEngine = yargs(hideBin(process.argv));
const args = argsEngine
  .wrap(argsEngine.terminalWidth())
  .env('J4_ADVENT_06')
  .options({
    input: {
      alias: 'i',
      type: 'string',
      description: 'The input file to run this algorithm on',
      demandOption: true,
    },
    coords: {
      alias: 'c',
      type: 'array',
      description:
        'A set of known node coordinates - defined by node,x,y in each input',
    },
    seek: {
      type: 'number',
      description: 'Seek the coordinates of a given node within the graph',
    },
    debug: {
      type: 'boolean',
      default: false,
      description: 'Enable debug logging',
    },
  })
  .help()
  .parseSync();

const log = Logger.Instance(args.debug);

log.logLine(`Looking up file at location ${args.input}...`);
const inputLines = exportLinesFromFile(args.input);

log.logLine(`Discovered ${inputLines.length} lines in puzzle input`);
const nodeGraph = translateInputsToConnections(inputLines);
log.logLine(`Discovered graph with ${nodeGraph.size} distinct nodes`);

if (args.seek) {
  const discoveredCoords = calculateCoordinates(
    nodeGraph,
    translateArgsInputToCoordinates(args.coords),
    args.seek,
  );
  log.logLine(
    `Discovered coordinates of node ${args.seek} - ${JSON.stringify(discoveredCoords.coordinates)}`,
  );
} else {
  const centreNode = lookupCentreNode(nodeGraph);
  log.logLine(`Discovered centre node of ${centreNode.node} within the graph`);
}
