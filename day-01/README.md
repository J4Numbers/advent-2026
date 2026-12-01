# Day 1

> Written in TypeScript

## Part one

An input is provided with a single ID per line. The number of occurrences of each ID should
be tallied, and the three most common ID should be multiplied together.

### Example

Given the following input file:

```txt
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
```

The most common IDs are `76`, `57` and `43`, multiplied together, gives a result of `186276`.

## Part two

Part two asks for the inverse of the previous part, and for the least common IDs to be multiplied
together.

### Example

Given the previous example input, the three least common IDs are `45`, `78`, and `55`, which,
when multiplied together, give `193050`.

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

An optional debug mode is also included, with can be triggered with the `--debug` flag.
