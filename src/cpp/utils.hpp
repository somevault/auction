#pragma once

#include <string>

void ltrim(std::string & s) {
	int last_index = s.find_first_not_of(" \t");
	if(last_index == s.npos) return;
	s.erase(0, last_index);
}
