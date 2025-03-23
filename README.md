## Style Guidelines
### Common
...
### Java
- Classes that are an implementation of `StaticStrategy`, `EvolvingStrategy`, or `Rng` must have their name start with the name of the corresponding base class, followed by an underscore, followed by the name of the implementation, such as `Strategy_Random` (actually, I should probably make it `StaticStrategy_Random`)
- Functions with side effects must have their name end in an underscore, such as `swap_()`.
    - Exceptions are:
        - Printing to and reading from the console.
### C++
...

## To Do
- Make sure style guidelines are followed, specifically the side effect rule when applied to methods such as `evolve()`, which should be `evolve_()`.