# Petri Lab: Grow Your First Colony

## 1. Description
Petri Lab is a Java console simulation of a bacterial colony living inside a Petri dish. Each `Microbe` manages its own energy, size, metabolism, division, and survival state with strict encapsulation. The `PetriDish` container stores microbes in a fixed-size array and advances the simulation step by step using discrete ticks. During each tick, microbes consume energy to survive, divide when they have enough energy, and can be fed or cleared out once they die.

## 2. How to Compile and Run
From the repository root directory:
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
![Main Output](docs/screenshots/main.png)
![Tests Output](docs/screenshots/tests.png)

## 4. Reflection Questions
- **Why are there no setters for `species`, `energy`, and `generation`?**
  A microbe's species is an immutable biological identity set at birth. Energy and generation represent internal lifecycle state that must only change through controlled domain rules (`eat()`, `live()`, and `divide()`), preventing external code from arbitrarily reviving dead microbes or faking lineage.
- **Why does `tick()` save `before = count` before running `live()` and `divide()`, even though a newborn daughter (energy <= 50) cannot divide on its first tick anyway?**
  Saving `before` ensures that only microbes present at the start of the tick participate in that tick's lifecycle. Even though a daughter cannot divide immediately, processing `slots` up to `count` without a fixed bound would cause newborn daughters added to the end of the array to immediately execute `live()` and lose energy in the very same tick they were born.
- **Bug encountered and fixed:**
  In `eat(int food)`, checking `if (energy + food > 100)` caused an integer overflow when testing with `Integer.MAX_VALUE`, wrapping the sum to a negative number. Changing the condition to `if (food > 100 - energy)` safely prevents overflow.

## 5. AI Use
Used Gemini to understand Java edge cases (integer overflow prevention and NaN range checks) and verify method signatures against the specification. All code, tests, UML diagram, and documentation were assembled and verified locally in IntelliJ IDEA.