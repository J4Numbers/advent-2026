use regex::Regex;
use crate::objects::PasswordDetails;

pub(crate) fn translate_input_file_to_puzzle_object(input_lines: Vec<String>) -> PasswordDetails {
    let mut password_details = PasswordDetails{
        seed: String::from(""),
        start_idx: 0,
        pwd_length: 0,
    };
    let seed_regex = Regex::new(r"^Seed: ([a-z]+)$").unwrap();
    let pwd_start_regex = Regex::new(r"^Password start: ([0-9]+)$").unwrap();
    let pwd_len_regex = Regex::new(r"^Password length: ([0-9]+)$").unwrap();

    for line in input_lines {
        seed_regex.captures_iter(&*line).for_each(|c| {
            password_details.seed = c.get(1).map_or("0", |m| m.as_str()).to_string()
        });
        pwd_start_regex.captures_iter(&*line).for_each(|c| {
            password_details.start_idx = c.get(1).map_or("0", |m| m.as_str()).parse::<u64>().unwrap() - 1
        });
        pwd_len_regex.captures_iter(&*line).for_each(|c| {
            password_details.pwd_length = c.get(1).map_or("0", |m| m.as_str()).parse::<u64>().unwrap()
        })
    }
    password_details
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_translate_good_password_details_to_object_is_accurate() {
        let input_file = vec![
            "Seed: abcdef".to_string(),
            "Password start: 10".to_string(),
            "Password length: 10".to_string(),
        ];
        let expected_details = PasswordDetails{
            seed: "abcdef".to_string(),
            start_idx: 9,
            pwd_length: 10,
        };

        let discovered_details = translate_input_file_to_puzzle_object(input_file);

        assert_eq!(discovered_details, expected_details)
    }
}
