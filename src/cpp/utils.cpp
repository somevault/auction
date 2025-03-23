#include "utils.hpp"

#include <iostream>
#include <unordered_map>
#include <unordered_set>
#include <vector>

bool isEqual(char const* a, char const* b) {
	while(true) {
		if(*a != *b) return false;
		if(*a == '\0' && *b == '\0') return true;
		a++, b++;
	}
}