#include <array>
#include <iostream>
#include <unordered_map>
#include <unordered_set>

#include "consoleParsing.hpp"

// Main class - user input etc
// Behaviour: Parameters specified via the console will overwrite parameters in the config file.
// If a parameter isn't defined in either the file or the console, the program will interactively ask for input.
int main(int const argc, char const *const *const argv) {
	const std::string USAGE_STRING = "Usage:\n\tFlags:\n\t\t[-h | --help] Prints this guide\n"
	"\tParameters:\n\t\t[-s | --stability] The world's stability\n\t\t[-p | --path] Path to config file";

	// Define all possible flags and parameters in consoleParsing.cpp
	argument_parser::initializeParameters(argc, argv);
	if(argument_parser::isFlagSet("-h")) {
		std::cout << USAGE_STRING << std::endl;
		return 0;
	}
	std::string configFilePath {argument_parser::getParameter("-f")};
	if(!configFilePath.empty()) argument_parser::fromFile(configFilePath);

	return 0;
}