
# Simple Calculator

A basic Java console calculator that supports addition, subtraction, multiplication, integer division, and modulus for two integers.

## Requirements

- Java Development Kit (JDK) installed
- `javac` and `java` available on your command line

## Compile and run

From the project root, run:

```bash
mkdir out
javac -d out src/Main.java src/Addition.java src/Substraction.java src/Multiplication.java src/Division.java src/Modulus.java
java -cp out Main
When prompted, select an operation:

Option	Operation
1	Addition
2	Subtraction
3	Multiplication
4	Division
5	Modulus
Then enter the two integers.

Notes
Division uses integers, so any fractional part is discarded.
The second number must not be 0 for division or modulus.
The source class is named Substraction (rather than the usual spelling, Subtraction).
Code
