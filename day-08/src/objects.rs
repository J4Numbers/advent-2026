#[derive(Clone, Hash, Eq, PartialEq, Debug)]
pub struct FileContents {
    pub lines: Vec<str>,
}
