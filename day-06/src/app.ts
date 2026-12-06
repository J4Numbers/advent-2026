/**
 * Main functional class for the puzzle. Orchestrates other functions to provide the answer
 * and translates inputs from the user as required.
 */
import yargs from 'yargs';
import { hideBin } from 'yargs/helpers';

import { lookupCentreNode } from './lib/dijkstra.ts';
import { exportLinesFromFile } from './lib/fileio.ts';
import { Logger } from './lib/logger.ts';
import { translateInputsToConnections } from './lib/utils.ts';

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

const centreNode = lookupCentreNode(nodeGraph);
log.logLine(`Discovered centre node of ${centreNode.node} within the graph`);
