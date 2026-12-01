import { expect } from 'chai';
import { describe, it } from 'mocha';

import { exportIdentifiersFromFile } from '../../../src/lib/fileio.ts';

describe('The fileIO functionality', () => {
  it('Should return all values found within a test file', () => {
    const fileName = 'test/files/test-input-1.txt';
    const expectedOut = [1, 2, 3, 4, 5];

    const returned = exportIdentifiersFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });

  it('Should return nothing for an empty file', () => {
    const fileName = 'test/files/test-input-blank.txt';
    const expectedOut: number[] = [];

    const returned = exportIdentifiersFromFile(fileName);

    expect(returned).to.deep.equal(expectedOut);
  });
});
