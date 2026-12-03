/**
 * Main functional class for the puzzle. Orchestrates other functions to provide the answer
 * and translates inputs from the user as required.
 */
import yargs from 'yargs';
import { hideBin } from 'yargs/helpers';

import { exportCoordinatesFromFile } from './lib/fileio.ts';
import { discoverAllSquaresInGrid } from './lib/grid-search.ts';
import { Logger } from './lib/logger.ts';

const argsEngine = yargs(hideBin(process.argv));
const args = argsEngine
  .wrap(argsEngine.terminalWidth())
  .env('J4_ADVENT_03')
  .options({
    input: {
      alias: 'i',
      type: 'string',
      description: 'The input file to run this algorithm on',
      demandOption: true,
    },
    rotate: {
      type: 'boolean',
      default: false,
      description: 'Enable rotation checks for squares',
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
const coordinateList = exportCoordinatesFromFile(args.input);

log.logLine(`Discovered ${coordinateList.length} trees in puzzle input`);

const discoveredSquares = discoverAllSquaresInGrid(coordinateList, args.rotate);
log.logLine(`Discovered ${discoveredSquares.length} squares in the grid`);
