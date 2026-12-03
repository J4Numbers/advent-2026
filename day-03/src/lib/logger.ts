/**
 * Utility class for allowing central logging within this application.
 */
import pino from 'pino';

/**
 * Class for central logging.
 */
export class Logger {
  private static _instance: Logger;
  private logger: pino.Logger;

  /**
   * Build up the logger to use for the rest of this application.
   * @param debug Whether to print out debug output
   */
  constructor(debug: boolean) {
    this.logger = pino({
      level: debug ? 'debug' : 'info',
      transport: {
        target: 'pino-pretty',
        options: {
          colorize: true,
        },
      },
    });
  }

  /**
   * Log out a line at debug level
   * @param line The line to log
   */
  debugLine(line: string) {
    this.logger.debug(line);
  }

  /**
   * Log out a line at info level
   * @param line The line to log
   */
  logLine(line: string) {
    this.logger.info(line);
  }

  /**
   * Singleton worker for running up an instance of the logger.
   *
   * @param debug Whether to enable debug logging
   * @constructor Logger Generates new logger if one does not already exist
   */
  public static Instance(debug?: boolean) {
    if (!Logger._instance) {
      Logger._instance = new this(debug ?? false);
    }
    return Logger._instance;
  }
}
