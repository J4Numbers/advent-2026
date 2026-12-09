#[derive(Clone, Hash, Eq, PartialEq, Debug)]
pub struct PasswordDetails {
    pub seed: String,
    pub start_idx: u64,
    pub pwd_length: u64,
}
