use std::cmp::{max, min};
use crate::objects::{IterationPartialPassword, PasswordDetails};

fn generate_triangle_number_base_for_iteration(iteration: u64) -> u64 {
    return iteration * (iteration+1) / 2
}

fn identify_iterations_required_for_password(seed_len: u64, start_idx: u64, pwd_length: u64) -> Vec<IterationPartialPassword> {
    let flex_idx = start_idx as i32;
    let full_pwd_idx = (start_idx + pwd_length) as i32;

    let mut indexed_needed: Vec<IterationPartialPassword> = vec![];

    let mut prev_working_total: i32 = 0;
    let mut working_total: i32 = seed_len as i32;
    let mut idx: u64 = 0;

    while working_total < full_pwd_idx {
        if flex_idx < working_total {
            if flex_idx < prev_working_total {
                indexed_needed.push(
                    IterationPartialPassword{
                        iteration: idx,
                        start_idx: 0,
                        read_len: idx,
                    }
                );
            } else {
                indexed_needed.push(
                    IterationPartialPassword {
                        iteration: idx,
                        start_idx: (flex_idx - prev_working_total) as u64,
                        read_len: (working_total - flex_idx) as u64,
                    }
                );
            }
        }
        idx += 1;
        prev_working_total = working_total;
        working_total = (seed_len + generate_triangle_number_base_for_iteration(idx)) as i32;
    }

    indexed_needed.push(
        IterationPartialPassword{
            iteration: idx,
            start_idx: max(flex_idx - prev_working_total, 0 as i32) as u64,
            read_len: (pwd_length as i32 - (min(flex_idx - prev_working_total, 0 as i32)).abs()) as u64,
        }
    );

    indexed_needed
}

fn identify_iterations_needed_for_iteration(seed_len: u64, iter_details: Vec<IterationPartialPassword>) -> Vec<IterationPartialPassword> {
    let mut iterations_to_investigate: Vec<IterationPartialPassword> = iter_details.clone();
    let mut iterations_discovered: Vec<IterationPartialPassword> = vec![];

    let mut limit = 5;

    while !iterations_to_investigate.is_empty() && limit > 0 {
        let iteration_under_investigation = iterations_to_investigate.pop().unwrap();
        println!("Investigating iteration {0} starting from {1} for {2} characters",
            iteration_under_investigation.iteration, iteration_under_investigation.start_idx, iteration_under_investigation.read_len);
        iterations_discovered.push(iteration_under_investigation);

        let working_base = generate_triangle_number_base_for_iteration(iteration_under_investigation.iteration - 1);
        println!("Investigating iteration for seed length {0}, start index {1}, and password length of {2}",
                 seed_len,
                 iteration_under_investigation.start_idx + working_base + seed_len,
                 iteration_under_investigation.read_len,
        );
        let sub_iterations = identify_iterations_required_for_password(
            seed_len,
            iteration_under_investigation.start_idx + working_base + seed_len,
            iteration_under_investigation.read_len);
        println!("Discovered {0} sub-iterations from iteration {1}", sub_iterations.len(), iteration_under_investigation.iteration);
        for sub_iteration in sub_iterations {
            println!("Discovered sub-iteration {0} - start {1} for {2} chars", sub_iteration.iteration, sub_iteration.start_idx, sub_iteration.read_len);
            if !iterations_discovered.contains(&sub_iteration) && !iterations_to_investigate.contains(&sub_iteration) {
                println!("Unseen iteration of {0} has been added to investigations", sub_iteration.iteration);
                iterations_to_investigate.push(sub_iteration)
            }
        }
        limit -= 1
    }

    iterations_discovered.sort_by(|a, b| a.iteration.cmp(&b.iteration));
    return iterations_discovered
}

fn iterate_password_extension(input_seed: String, iteration: u64) -> String {
    let extended_password = input_seed.get(iteration as usize -1..iteration as usize *2 -1).unwrap().chars().rev().collect::<String>();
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
    return generated_password.get((password_details.start_idx) as usize..(password_details.start_idx + password_details.pwd_length) as usize).unwrap().to_string()
}

#[cfg(test)]
mod test_puzzle_functionality {
    use super::*;

    #[test]
    fn test_iterations_needed_for_given_password_returns_list_of_iterations_needed_to_generate_password() {
        let expected_needed_iterations = vec![
            IterationPartialPassword{ iteration: 3, start_idx: 2, read_len: 1 },
            IterationPartialPassword{ iteration: 4, start_idx: 0, read_len: 4 },
        ];

        let discovered_needed_iterations = identify_iterations_required_for_password(4, 9, 5);

        assert_eq!(discovered_needed_iterations, expected_needed_iterations)
    }

    #[test]
    fn test_iterations_needed_for_given_password_returns_correct_list_for_worked_example() {
        let expected_needed_iterations = vec![
            IterationPartialPassword{ iteration: 10, start_idx: 9, read_len: 1 },
            IterationPartialPassword{ iteration: 11, start_idx: 0, read_len: 7 },
        ];

        let discovered_needed_iterations = identify_iterations_required_for_password(5, 59, 8);

        assert_eq!(discovered_needed_iterations, expected_needed_iterations)
    }

    #[test]
    fn test_iterations_needed_for_given_password_returns_single_list_when_password_is_within_one_iteration() {
        let expected_needed_iterations = vec![
            IterationPartialPassword{ iteration: 10, start_idx: 4, read_len: 4 },
        ];

        let discovered_needed_iterations = identify_iterations_required_for_password(5, 54, 4);

        assert_eq!(discovered_needed_iterations, expected_needed_iterations)
    }

    #[test]
    fn test_iterations_needed_for_given_password_returns_reading_complete_iteration_for_longer_password() {
        let expected_needed_iterations = vec![
            IterationPartialPassword{ iteration: 3, start_idx: 1, read_len: 2 },
            IterationPartialPassword{ iteration: 4, start_idx: 0, read_len: 4 },
            IterationPartialPassword{ iteration: 5, start_idx: 0, read_len: 4 },
        ];

        let discovered_needed_iterations = identify_iterations_required_for_password(5, 9, 10);

        assert_eq!(discovered_needed_iterations, expected_needed_iterations)
    }

    #[test]
    fn test_identify_iterations_needed_for_iteration_returns_exhaustive_list_of_specific_iterations_needed_in_iteration_order() {
        let initial_iterations_requested = vec![
            IterationPartialPassword{ iteration: 10, start_idx: 4, read_len: 4 },
        ];
        let expected_iteration_chain = vec![
            IterationPartialPassword{ iteration: 1, start_idx: 0, read_len: 1 },
            IterationPartialPassword{ iteration: 2, start_idx: 1, read_len: 2 },
            IterationPartialPassword{ iteration: 3, start_idx: 1, read_len: 2 },
            IterationPartialPassword{ iteration: 4, start_idx: 0, read_len: 4 },
            IterationPartialPassword{ iteration: 5, start_idx: 0, read_len: 4 },
            IterationPartialPassword{ iteration: 10, start_idx: 4, read_len: 4 },
        ];

        let discovered_iteration_chain = identify_iterations_needed_for_iteration(5, initial_iterations_requested);

        assert_eq!(discovered_iteration_chain, expected_iteration_chain)
    }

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
            start_idx: 15,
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
            start_idx: 59,
            pwd_length: 8,
        };
        let expected_password = "dceacbed".to_string();

        let discovered_password = execute_password_fetch(input_details);

        assert_eq!(discovered_password, expected_password)
    }
}
