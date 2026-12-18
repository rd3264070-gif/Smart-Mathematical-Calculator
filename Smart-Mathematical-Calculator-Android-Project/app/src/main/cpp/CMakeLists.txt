cmake_minimum_required(VERSION 3.22.1)
project("calculator")

add_library(
    calculator
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    calculator
    ${log-lib}
)
