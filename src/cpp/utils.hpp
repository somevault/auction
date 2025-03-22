#pragma once
// #include "utils.cpp"

#include <iostream>
#include <unordered_set>
#include <vector>

// Used to query console parameters
bool isEqual(char* a, const char* b);
const std::string getConsoleParameter(std::string key);
void initializeParameters(const std::vector<std::vector<std::string>> validParameters, int argc, char** argv);