## Style Guidelines
### Common
...
### Java
- Classes that are an implementation of `StaticStrategy`, `EvolvingStrategy`, or `Rng` must have their name start with the name of the corresponding base class, followed by an underscore, followed by the name of the implementation, such as `Strategy_Random` (actually, I should probably make it `StaticStrategy_Random`)
- Functions with side effects must have their name end in an underscore, such as `swap_()`.
    - Exceptions are:
        - Printing to and reading from the console.
### C++
- For now, auctionProject.cpp should be the only .cpp file in the project. All other functionality should be defined directly in the included headers.
- Currently, snake_case is used for namespaces, PascalCase for classes/structs, camelCase for variables and functions, and UPPER_CASE for constants and macros.
    - Consider using snake_case for files, variables and functions.
- The `const` keyword should always follow its type, such as `char const *const string;`.

## To Do
- Features:
    - [C++] functional parity with Java version
    - Games with more than 2 parties (how would statistics be handled?)
- Style:
    - [C++] refactor code (the console parser is run once, it doesn't need to be optimized, it needs to be readable)
    - Decide: Should a similar style rule for side effects apply to the C++ source code (const functions?)?