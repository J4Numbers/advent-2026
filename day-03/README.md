# Day 3

> Written in TypeScript

## Part one

We are given a grid puzzle input which describes a forest. A space in the grid can either be
blank (`.`) or contain a tree (`#`). With this input, we must calculate the number of square
boxes we can draw between trees.

### Example

Given the grid:

```text
#..#
.##.
.##.
#..#
```

Two squares can be drawn on the outer edge, and on the inner four trees.

## Part two

The squares can now be rotated within the grid and we must discover all of those squares.

The following are examples of possible rotations:

```text
#...#
.....
.....
.....
#...#

.#...
....#
.....
#....
...#.

..#..
.....
#...#
.....
..#..

....#..
.......
#......
.......
......#
.......
..#....
```

### Example

Given the following grid:

```text
#..#..#
.......
.......
#..#..#
.......
.......
#..#..#
```

This now contains six squares - 5 aligned, and one rotated.

## Running this program

This program requires that Node is installed (an `.nvmrc` file is provided against the current
LTS for convenience). To start with this program, run the following:

```shell
npm i
```

To run the program against a given file, use the following:

```shell
node src/app.js -i my/input/file/location.txt
```

To run the program in rotate mode for part two, include the `--rotate` flag.

An optional debug mode is also included, with can be triggered with the `--debug` flag.
