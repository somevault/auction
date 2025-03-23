#include "consoleParsing.hpp"

#include <string>
#include <unordered_map>
#include <unordered_set>

using namespace std;

using Byte = unsigned char;

static unordered_map<string, Byte> const PARAMETERS {
    {"-s", 0}, {"--stability", 0},
    {"--path", 1}, {"--file-path", 1}, {"-f", 1}, {"--file", 1}, {"-p", 1}, {"-c", 1}, {"--config", 1}, {"--config-file", 1}
};
static unordered_map<string, Byte> const FLAGS {
    {"-h", 0}, {"--help", 0}, {"-u", 0}, {"--usage", 0}
};

static unordered_map<Byte, char const *> parametersGiven;
static unordered_set<Byte> flagsGiven;

void initializeParameters(int const argc, char const *const * const argv) {
	bool isParam {false};
	Byte currentParam;
	for(int i {1}; i < argc; i++) {
		if(isParam) {
			parametersGiven.insert({currentParam, argv[i]});
			isParam = false;
		}

		if(PARAMETERS.contains(argv[i])) {
			isParam = true;
			currentParam = PARAMETERS.at(argv[i]);
		} else if(FLAGS.contains(argv[i])) {
			flagsGiven.insert(FLAGS.at(argv[i]));
		}
	}
}

bool isFlagSet(std::string const key) {return flagsGiven.contains(FLAGS.at(key));}
string getParameter(std::string const key) {return parametersGiven.at(PARAMETERS.at(key));}