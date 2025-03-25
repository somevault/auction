#pragma once

#include <fstream>
#include <iostream>
#include <string>
#include <unordered_map>
#include <unordered_set>

#include "utils.hpp"

namespace argument_parser {
	using Byte = unsigned char;

	static std::unordered_map<std::string, Byte> const PARAMETERS { // The Bytes are used as keys to another map, so they technically just function like pointers
		{"-s", 0}, {"--stability", 0},
	    {"-p", 1}, {"--path", 1}, {"--file-path", 1}, {"-f", 1}, {"--file", 1}, {"-c", 1}, {"--config", 1}, {"--config-file", 1}, {"-o", 1}, {"--options", 1}
	};
	static std::unordered_map<std::string, Byte> const FLAGS {
	    {"-h", 0}, {"--help", 0}, {"-u", 0}, {"--usage", 0}
	};

	static std::unordered_map<Byte, std::string> parametersGiven; // Could probably make this an array
	static std::unordered_set<Byte> flagsGiven;

	bool isFlagSet(std::string const key) {return flagsGiven.contains(FLAGS.at(key));}

	// Returns the value associated with the console parameter, or an empty string if absent
	std::string getParameter(std::string const key) {
		Byte b {PARAMETERS.at(key)};
		if(parametersGiven.contains(b)) return parametersGiven.at(b);
		return std::string();
	}

	static void handleNextArg(std::string arg) {
		static bool isParam {false};
		static Byte currentParam;
		if(isParam) {
			parametersGiven.emplace(currentParam, arg); // Insert if empty (won't overwrite)
			isParam = false;
		} else if(PARAMETERS.contains(arg)) {
			isParam = true;
			currentParam = PARAMETERS.at(arg);
		} else if(FLAGS.contains(arg)) {
			flagsGiven.insert(FLAGS.at(arg));
		} else {
			std::cout << "Unknown console parameter provided: " << arg << std::endl;
		}
	}

	void fromFile(std::string filePath) {
		std::ifstream fileStream(filePath);
		if(!fileStream.is_open()) {
			std::cout << "Error opening config file." << std::endl;
			return;
		}
		std::string into;
		while(getline(fileStream, into))
    	{
	    	ltrim(into, " \t");
			if(into.at(0) == '#') continue;
			for(auto s : split(into, " \t")) {
				handleNextArg(s);
			}
    	}
   		fileStream.close();
	}

	void initializeParameters(std::vector<std::string> argv) {
		for(int i {1}; i < argv.size(); i++) {
			handleNextArg(argv[i]);
		}
		std::string configFilePath = getParameter("-o");
		if(configFilePath.empty()) {
			std::cout << "No config file provided" << std::endl;
			return;
		}
		fromFile(configFilePath);
	}
}
