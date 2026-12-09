use crate::objects::PasswordDetails;

fn iterate_password_extension(input_seed: String, iteration: u64) -> String {
    let extended_password = input_seed.get(iteration as usize -1..iteration as usize *2 - 1).unwrap().chars().rev().collect::<String>();
    return input_seed + &extended_password;
}

fn extend_seed_to_length(input_seed: String, min_length_allowed: u64) -> String {
    let mut ongoing_password = input_seed.clone();
    let mut iter = 1;
    while ongoing_password.len() < min_length_allowed as usize {
        ongoing_password = iterate_password_extension(ongoing_password, iter);
        iter += 1;
    }
    ongoing_password
}

pub(crate) fn execute_password_fetch(password_details: PasswordDetails) -> String {
    let generated_password = extend_seed_to_length(password_details.seed, password_details.start_idx + password_details.pwd_length);
    return generated_password.get((password_details.start_idx -1) as usize..(password_details.start_idx + password_details.pwd_length -1) as usize).unwrap().to_string()
}

#[cfg(test)]
mod test_puzzle_functionality {
    use super::*;

    #[test]
    fn test_iterate_password_extension_extends_by_single_start_character() {
        let input_string = "abc".to_string();
        let expected_string = "abca".to_string();

        let discovered_string = iterate_password_extension(input_string, 1);

        assert_eq!(discovered_string, expected_string)
    }

    #[test]
    fn test_iterate_password_extension_extends_by_multiple_characters_in_reverse_order() {
        let input_string = "abcdea".to_string();
        let expected_string = "abcdeacb".to_string();

        let discovered_string = iterate_password_extension(input_string, 2);

        assert_eq!(discovered_string, expected_string)
    }

    #[test]
    fn test_iterate_password_extension_extends_by_long_iterations_in_reverse_order() {
        let input_string = "abcdefghij".to_string();
        let expected_string = "abcdefghijgfed".to_string();

        let discovered_string = iterate_password_extension(input_string, 4);

        assert_eq!(discovered_string, expected_string)
    }

    #[test]
    fn test_extending_string_to_length_will_return_string_of_at_least_minimum_requested_size() {
        let input_string = "abcdefghij".to_string();
        let min_password_length = 20 as u64;
        let expected_string = "abcdefghijacbedcgfed".to_string();

        let discovered_string = extend_seed_to_length(input_string, min_password_length);

        assert_eq!(discovered_string, expected_string)
    }

    #[test]
    fn test_fetching_password_from_password_details_returns_accurate_password() {
        let input_details = PasswordDetails{
            seed: "abcdefghij".to_string(),
            start_idx: 16,
            pwd_length: 4,
        };
        let expected_password = "cgfe".to_string();

        let discovered_password = execute_password_fetch(input_details);

        assert_eq!(discovered_password, expected_password)
    }

    #[test]
    fn test_fetching_password_from_password_details_is_correct_for_worked_example() {
        let input_details = PasswordDetails{
            seed: "abcde".to_string(),
            start_idx: 60,
            pwd_length: 8,
        };
        let expected_password = "dceacbed".to_string();

        let discovered_password = execute_password_fetch(input_details);

        assert_eq!(discovered_password, expected_password)
    }
}
