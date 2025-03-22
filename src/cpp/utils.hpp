#pragma once
// #include "utils.cpp"


#include <string>
#include <vector>

// Used to query console parameters
bool isEqual(char const* a, char const* b);
const std::string getConsoleParameter(std::string key);
void initializeParameters(const std::vector<std::vector<std::string>> validParameters, const int argc, const char* const* argv);