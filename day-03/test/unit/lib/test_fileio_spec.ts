import { expect } from 'chai';
import { describe, it } from 'mocha';

import { exportCoordinatesFromFile } from '../../../src/lib/fileio.ts';

describe('The fileIO functionality', () => {
  it('Should return all values found within a test file', () => {
    const fileName = 'test/files/test-input-1.txt';
    const expectedOut = [
      { x: 0, y: 0 },
      { x: 4, y: 0 },
      { x: 0, y: 4 },
      { x: 4, y: 4 },
    ];

    const returned = exportCoordinatesFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });

  it('Should return nothing for an empty file', () => {
    const fileName = 'test/files/test-input-blank.txt';
    const expectedOut: number[] = [];

    const returned = exportCoordinatesFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });
});
