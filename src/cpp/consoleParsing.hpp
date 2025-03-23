#pragma once

#include <string>
#include <unordered_map>
#include <unordered_set>
#include <vector>

void initializeParameters(int const argc, char const *const *const argv);
bool isFlagSet(std::string const key);
std::string getParameter(std::string const key);