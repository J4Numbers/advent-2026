# Day 6 - Trash Compactor

> Written in Rust

## Part one

Given an instruction input for a password, we must first generate that password according to
some rules. The instruction set describes three things:

* The seed
* The password start
* The password length

in the format of

```text
Seed: abcde
Password start: 60
Password length: 8
```

We generate the password by performing `1..X` iterations and asking for each iteration `N`,
take `N` characters from the `N`th position in the seed, and append them in reverse to the
end of the password seed.

Once we have enough characters to reach the start location and the length of the password,
it's simply ripped out and used as it is.

### Example

For the example above, we iterate through the algorithm like so:

```text
Step 1:
abcde
^    v
abcdea

Step 2:
abcdea
 ^^   vv
abcdeacb

Step 3:
abcdeacb
  ^^^   vvv
abcdeacbedc
```

Until we reach step `11`, which will have generated enough characters for us. The final
password for this example is `dceacbed`.

## Part two

Part two now says that the actual password start location is the password start location
in the file... Plus `100000000000000`. No other changes.

### Example

With the given example above, the start location is now `100000000000060`. The password
is now `edebcaac`.

## This script

This script uses Rust and can be run with the following command:

```shell
cargo run -- -i input.txt
```

Debug logging can be enabled with `RUST_LOG=debug` as a command prefix.

A test suite has been provided with this library, and can be run with the following:

```shell
cargo test
```
