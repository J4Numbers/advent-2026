# Day 6

> Written in TypeScript

## Part one

We are given a file which describes nodes in a squared graph, where each line
describes a node, and the nodes it connects to in a rigid grid.

I.e, a file of:

```text
1-2,3
2-4
3-4
```

Describes a total of four nodes which are connected (connections are bi-directional).
`1` is connected to `2` and `3`, `2` is connected to `4`, and `3` is also connected
to `4`. This can therefore be expressed as:

```text
1--3
|  |
2--4
```

We want to know which node is in the centre of the grid.

### Example

Given the input:

```text
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3
```

Which describes:

```text
4--9--2
|  |  |
1--6--5
|  |  |
3--8--7
```

The node in the middle of this grid is `6`.

## Part two

Part two involves fixing the grid to a coordinate system with some known starting coordinates.

We know that ID `1` is at `47, 30`, that ID `2` is at `29, 59`, and that ID `3` is at `56, 35`.

With those starting locations, we want to know the coordinates of the node with ID `2026`.

### Example

For the initial example above, assuming the following fixed coordinates (due to the smaller
grid) of:

* ID `1` at `11,20`
* ID `2` at `10,22`
* ID `3` at `12,20`

Then the centre node of `6` has the coordinates `12,22`.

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

To enable part two, the additional options of `-c <nodeId,x,y>` and `--seek <nodeId>` are
available. An example of using them with part two is:

```shell
node src/app.js -i my/input/file/location.txt --seek 2026 -c 1,47,30 -c 2,29,59 -c 3,56,35
```

An optional debug mode is also included, with can be triggered with the `--debug` flag.
