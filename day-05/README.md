# Day 5

> Written in Kotlin

## Part one

Part one is an exercise in finding all the distinct values from following up to three
instructions from an instruction set.

Where the starting value is `0` and the following instructions _may_ be available
(depending on the puzzle input) (where `A` and `B` represent numeric values):

* `[A]` - Append `A` to the working total (if the working total is `0`, then this is
  the new working total). I.e. `15 -> [3] = 153`
* `[*A]` - Multiply the working total by `A`. I.e. `15 -> [*4] = 60`
* `[/A]` - Divide the working total by `A`, rounded down. I.e. `16 -> [/7] = 2`
* `[A->B]` - Replace all instances of `A` with `B` in the working total. I.e.
  `101 -> [1->2] = 202`
* `[oct]` - Translate the provided number into its octal form . I.e. `60 -> [oct] = 74`
* `[bksp]` - Remove the rightmost digit from the working total. If the working total is
  one digit (`[0-9]`), then the new working total is `0`

Our final output value is the sum of all distinct numbers after `X` instructions.

### Example

Given the instruction set:

```text
[9] [*9] [/2] [1->9] [oct] [bksp]
```

The following are the distinct final values available after _at most_ `3` instructions:

```text
0: (no buttons pushed)
1: [9][oct][bksp]
2: [9][/2][/2]
4: [9][/2]
5: [9][oct][/2]
8: [9][*9][bksp]
9: [9]
11: [9][oct]
13: [9][oct][oct]
36: [9][/2][*9]
40: [9][*9][/2]
49: [9][9][/2]
81: [9][*9]
89: [9][*9][1->9]
99: [9][9]
119: [9][oct][9]
121: [9][*9][oct]
143: [9][9][oct]
729: [9][*9][*9]
819: [9][*9][9]
891: [9][9][*9]
999: [9][9][9]
```

The sum of all of these numbers is `4268`

## Part two

Part two now asks for all possible 4-digit numbers which can be created with any button
presses. There is no more limit at this point, and we are more interested in all the
possible numbers in the search space from the given inputs.

When a number would exceed 4 digits (i.e. `1000 + APPEND 1`) the instruction is ignored.

### Example

Given the previous example, the new sum of all distinct numbers is `35332647`

## Running this program

This script uses Kotlin and requires compilation before it can be run:

```shell
mvn clean package
java -jar <program> input.txt <total|limit> [limitCount]
```

Where `limit 3` will run the first part of the program, and `total` will run part two.

To enable debug logging, please provide the additional option of -Dlog.level=debug, i.e.:

```shell
java -Dlog.level=debug -jar <program> input.txt <total|limit> [limitCount]
```

A test package has been provided which can be run with:

```shell
mvn clean test
```
