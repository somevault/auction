#include "utils.hpp"

#include <iostream>
#include <unordered_map>
#include <vector>

using namespace std;

bool isEqual(char const* a, char const* b) {
	while(true) {
		if(*a != *b) return false;
		if(*a == '\0' && *b == '\0') return true;
		a++, b++;
	}
}

static unordered_map<string, const string&> parameters;

const string getConsoleParameter(string key) {return parameters.at(key);}

void initializeParameters(vector<vector<string>> validParameters, const int argc, const char *const *argv) {
	for(int i {1}; i < argc; i++) {
		const char* str = argv[i];
		cout << str << endl;
	}
}