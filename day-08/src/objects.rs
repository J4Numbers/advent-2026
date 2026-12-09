use std::fmt::Debug;
use std::hash::Hash;

#[derive(Clone, Hash, Eq, PartialEq, Debug)]
pub struct PasswordDetails {
    pub seed: String,
    pub start_idx: u64,
    pub pwd_length: u64,
}

#[derive(Clone, Copy, Hash, Eq, PartialEq, Debug)]
pub struct IterationPartialPassword {
    pub iteration: u64,
    pub start_idx: u64,
    pub read_len: u64,
}
