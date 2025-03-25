#pragma once

#include <string>
#include <vector>

[[nodiscard]]
std::vector<std::string> charPointerArrayToStringVector(int const argc, char const *const *const argv) {
	std::vector<std::string> ret;
	for(int i {0}; i < argc; i++) {
		ret.push_back(argv[i]);
	}
	return ret;
}

void ltrim(std::string & s, std::string const & delimiter) {
	int last_index = s.find_first_not_of(delimiter);
	if(last_index == s.npos) return;
	s.erase(0, last_index);
}

[[nodiscard]]
std::vector<std::string> split(std::string const & s, std::string const & delimiter) {
	std::vector<std::string> ret;

	ulong startIndex {0}, index {s.find_first_of(delimiter)}, nextIndex {s.find_first_not_of(delimiter, index)};
	while(true) {
		ret.push_back(s.substr(startIndex, index - startIndex));
		if(nextIndex == std::string().npos) return ret;
		startIndex = nextIndex;
		index = s.find_first_of(delimiter, startIndex);
		nextIndex = s.find_first_not_of(delimiter, index);
	}
}
