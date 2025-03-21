#pragma once
#include "utils.cpp"

#include <iostream>

// Used to query console parameters
constexpr bool isEqual(char* a, const char* b);
const string getConsoleParameter(string key);
void initializeParameters(const unordered_set<const vector<const string>> validParameters, int argc, char** argv);