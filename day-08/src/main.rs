extern crate pretty_env_logger;

mod fileio;
mod objects;

use std::env;
use clap::Parser;

#[derive(Parser, Debug)]
#[command(author, version, about, long_about = None)]
struct ProgArgs {
    #[arg(short, long)]
    input: String,
}

/// Kick off the main program
fn main() {
    if env::var("RUST_LOG").is_err() {
        env::set_var("RUST_LOG", "info");
    }

    pretty_env_logger::init();

    let args = ProgArgs::parse();
    let file_contents = fileio::read_file(&args.input);

    log::info!(
        "Found {:?} lines in our file",
        file_contents.lines.len());
}
