# Day 1

> Written in Java

## Part one

We are given the repeating step order of `roygbv` and a program input of a
sequence of those characters, we must calculate the total steps taken while
following those instructions, assuming that we start at the first `r`.

Assuming we start at `r`, an initial instruction of `o` would result in a
journey of `1` step. If the next instruction was `g`, we would then travel
`2` steps. If the third instruction was `g` again, we would travel an
additional `6` steps to the next `g` location, resulting in a total journey
of `9` steps.

### Examples

The following additional worked examples are available:

* An instruction set of `obbvb` would travel a total distance of `16`.
* An instruction set of `roygbv` would travel a total distance of `11`.
* An instruction set of `vbgyor` would travel a total distance of `30`.
* An instruction set of `vvvvvv` would travel a total distance of `35`.

## Part two

Now we want to optimise the instruction set we've been given to generate the
longest journey from those instructions. In practise, this means grouping all
instructions together in order from `r -> v -> b -> g -> y -> o`.

For a program input of `rybryb`, this would be an initial re-order to `rrbbyy`,
generating a total distance of `32`.

### Examples

The following additional worked examples are available:

* An instruction set of `vrvbvg` would be changed to `rvvvbg`, with a total
  distance of `33`.
* An instruction set of `groovyyoyo` would be changed to `rvgyyyoooo`, with a
  total distance of `55`.
* An instruction set of `roygbvroygbvroygbv` would be changed to `rrrvvvbbbgggyyyooo`,
  with a total distance of `103`.

## Running this program

This program requires that Java and Maven are installed - with a minimum Java
version of 25. To start with this program, run the following:

```shell
mvn clean package
```

To run the program against a given file, use the following:

```shell
java -jar target/advent-2026-day-02-*.jar -i input-file.txt
```

To trigger part two and run an optimised set of instructions, run:

```shell
java -jar target/advent-2026-day-02-*.jar -i input-file.txt -sort
```

Debug logging can be enabled by setting `LOG_LEVEL=debug` as an environment variable
before running the above commands.
