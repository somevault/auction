#include "utils.hpp"

#include <iostream>
#include <unordered_map>
#include <unordered_set>
#include <vector>

using namespace std;

constexpr bool isEqual(char* a, const char* b) {
	while(true) {
		if(*a != *b) return false;
		if(*a == '\0' && *b == '\0') return true;
		a++, b++;
	}
}

static unordered_map<string, const string&> parameters;

const string getConsoleParameter(string key) {return parameters.at(key);}

void initializeParameters(const unordered_set<const vector<const string>> validParameters, int argc, char** argv) {
	for(int i {1}; i < argc; i++) {
		char* str = argv[i];
		cout << str << endl;
	}
}