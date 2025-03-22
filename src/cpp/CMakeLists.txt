cmake_minimum_required(VERSION 3.15...3.31)
project(
  Auction
  VERSION 1.0
  LANGUAGES CXX)
set(CMAKE_CXX_STANDARD 17)
set(EXECUTABLE_OUTPUT_PATH build/)
add_executable(Auction auctionProject.cpp utils.cpp)

if (CMAKE_CXX_COMPILER_ID STREQUAL "GNU")
MESSAGE("CMake detcted G++ compiler, telling it to optimize")
set(CMAKE_CXX_FLAGS "-O1")
endif()