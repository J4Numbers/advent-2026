import { expect } from 'chai';
import { describe, it } from 'mocha';

import { exportLinesFromFile } from '../../../src/lib/fileio.ts';

describe('The fileIO functionality', () => {
  it('Should return all lines found within a test file', () => {
    const fileName = 'test/files/test-input-1.txt';
    const expectedOut = [
      '7-8',
      '6-9,8',
      '1-4,6',
      '5-7,6,2',
      '9-2,4',
      '3-1',
      '8-3',
    ];

    const returned = exportLinesFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });

  it('Should return nothing for an empty file', () => {
    const fileName = 'test/files/test-input-blank.txt';
    const expectedOut: number[] = [];

    const returned = exportLinesFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });
});
