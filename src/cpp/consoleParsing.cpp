// User reading the class must know whether the argument has an associated value or is simply a flag (such as "-h")
// If value is nullptr: No value present
// If not nullptr: If argument is a flag, it means it is present. Else, points towards the string of the argument
class ConsoleArgument {
    char const *const *value {nullptr}; // Normal pointer to const pointer to const chars

    constexpr bool isPresent() {return value != nullptr;}
    char const * get() {return *value;}
    char const *const * set(char* str) {
        value = &str;
        return value;
    }
    void setPresent() {value = 0;}
};