# Day 1

> Written in Java

## Part one

The input text contains several lines representing individual resources. Each resource
contains the following letters: `r`, `o`, `y`, `g`, `b`, `v`, and `?` for any unknown
substitutions.

i.e.

```text
rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???
```

We must calculate the minimum pattern size to repeat in for each instruction, where
`?` is a wildcard and can be substituted with anything. The pattern automatically cuts
off at the end of the line.

At the end, we must sum up all minimum pattern sizes.

### Example

Given the prior example, `rgbrgbrgb` is a repeating sequence of `rgb`, meaning our minimum
repeating pattern is of size `3`

* `?rv` can substitute the wildcard with `v` to make a repeating pattern of `vr` for a size of `2`
* `o??v???y` can repeat with `ovyvo` - a size of `5`
* `??bg?v??` can repeat with `bvbg` - a size of `4`
* `??b?????` can repeat on `b` - a size of `1`
* `???` can repeat on `r` - a size of `1`

Summing all the above pattern sizes together gives a result of `16`

## Part 2

Part two asks for the multiple lines to be collapsed into a single line. After that, the
same repetition check should be carried out.

### Example

Given the example:

```text
rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r
```

It can now be collapsed into:

```text
rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r
```

Which has a repeating pattern of `16` (`rrovbrgogryybvro`).

## Running this program

This program requires that Java and Maven are installed - with a minimum Java
version of 25. To start with this program, run the following:

```shell
mvn clean package
```

To run the program against a given file, use the following:

```shell
java -jar target/advent-2026-day-04-*.jar -i input-file.txt
```

To enable part two, include the flag `-collapse`.

Debug logging can be enabled by setting `LOG_LEVEL=debug` as an environment variable
before running the above commands.
