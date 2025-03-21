#include <iostream>
#include <unordered_map>

#include "utils.hpp"
#include "world.hpp"

// Main class - user input etc
// Behaviour: Parameters specified via the console will overwrite parameters in the config file.
// If a parameter isn't defined in either the file or the console, the program will interactively ask for input.
int main(int argc, char** argv) {
	const std::string USAGE_STRING = "Usage:\n[-h | --help] [-d | --days days]";

	char** cur = argv;
	for(int i {0}; i < argc; i++) {
		std::cout << cur << std::endl;
		std::cout << *cur << std::endl;
		if(isEqual(*cur, "-h") || isEqual(*cur, "-help")) {
			std::cout << USAGE_STRING << std::endl;
			return 0;
		}
		cur++;
	}

	World world {0.5};
	std::cout << world.stability << std::endl;

	const std::unordered_set<const std::vector<const std::string>> PARAMS {{"-s", "--stability"}, {"-o", "--options"}};
	initializeParameters(PARAMS, argc, argv);

	return 0;
}