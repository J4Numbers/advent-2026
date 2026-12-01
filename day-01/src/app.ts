/**
 * Main functional class for the puzzle. Orchestrates other functions to provide the answer
 * and translates inputs from the user as required.
 */
import yargs from 'yargs';
import { hideBin } from 'yargs/helpers';

import {
  countIdentifiers,
  multiplyBottomNumbers,
  multiplyTopNumbers,
} from './lib/counters.ts';
import { exportIdentifiersFromFile } from './lib/fileio.ts';
import { Logger } from './lib/logger.ts';

const argsEngine = yargs(hideBin(process.argv));
const args = argsEngine
  .wrap(argsEngine.terminalWidth())
  .env('J4_ADVENT_01')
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
const discoveredLines = exportIdentifiersFromFile(args.input);

log.logLine(`Discovered ${discoveredLines.length} lines in file`);
const countedIdentifiers = countIdentifiers(discoveredLines);

const topThree = multiplyTopNumbers(countedIdentifiers, 3);
const bottomThree = multiplyBottomNumbers(countedIdentifiers, 3);
log.logLine(`Multiplied top three numbers to give value of ${topThree}`);
log.logLine(`Multiplied bottom three numbers to give value of ${bottomThree}`);
