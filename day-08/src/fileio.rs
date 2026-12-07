use std::io;
use std::fs::File;
use std::io::BufRead;
use std::path::Path;
use regex::Regex;
use crate::objects::{FileContents};

/// Read a given file in according some basic rules, splitting it into different lines
/// as long as each line matches a given regex pattern.
///
/// # Arguments
///
/// * `file_loc` - The path location to the file that we're reading in
pub(crate) fn read_file<'h, P: std::convert::AsRef<Path>>(file_loc: P) -> FileContents {
    let mut file_contents = FileContents{
        lines: vec![],
    };
    if let Ok(lines) = read_lines(file_loc) {
        for test_line in lines {
            if let Ok(line) = test_line {
                file_contents.lines.push(line)
            }
        }
    }
    file_contents
}

/// Scan in all the lines of a given file, splitting them apart on newline and returning the
/// whole file, even if not all of the lines are valid.
///
/// # Arguments
///
/// * `file_loc` - The path location to the file we're reading in
fn read_lines<P>(file_loc: P) -> io::Result<io::Lines<io::BufReader<File>>> where P: AsRef<Path>, {
    let file = File::open(file_loc)?;
    Ok(io::BufReader::new(file).lines())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn read_file_returns_correct_expectations() {
        let discovered_lines = read_file("test/files/test-file-1.txt");
        assert_eq!(discovered_lines, FileContents{
            lines: vec![],
        })
    }

    #[test]
    fn test_read_unaligned_file_returns_correct_expectations() {
        let discovered_lines = read_file("test/files/test-file-blank.txt");
        assert_eq!(discovered_lines, FileContents{
            lines: vec![],
        })
    }
}
