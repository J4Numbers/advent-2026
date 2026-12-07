# Day 7

> Written in Kotlin

## Part one

We are given a set of instructions which describe coordinates within a grid. These come
in three distinct forms:

* `A` is at `x,y` - where `A` is a given node, and `x` and `y` are grid coordinates
* `A` is `±x,±y` from `B` - where `A` and `B` are nodes, and `±x` and `±y` describe the
  offset from `B` where `A` can be found
* `A` is between `B` and `C` - Where `A`, `B`, and `C` are all respective nodes. `A` is
  found at the exact midpoint between `B` and `C`, whatever that may be

One of the nodes is `SHOVEL`. We must find the grid location of this node.

### Example

Given the input:

```text
A is at 10606,13707
B is +17,-161 from A
C is -91,+60 from D
E is at 10379,13888
G is +0,-0 from H
SHOVEL is between F and C
F is at 9960,13817
D is between E and B
```

`SHOVEL` is between `F` and `C`, where `C` itself is offset `-91,+60` from `D`, and so on.

The final `SHOVEL` location is `10185,13797`.

## Part two

Part two now asks for us to instead look up `X`, which has a critical path with inverted
indirect relationships.

I.e.

```text
B is at 100,100
B is +50,-10 from A
X is +10,+20 from A
```

## Running this program

This script uses Kotlin and requires compilation before it can be run:

```shell
mvn clean package
java -jar <program> input.txt <node-id>
```

To enable debug logging, please provide the additional option of `-Dlog.level=debug`, i.e.:

```shell
java -Dlog.level=debug -jar <program> input.txt <node-id>
```

A test package has been provided which can be run with:

```shell
mvn clean test
```
