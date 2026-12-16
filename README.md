# Petri Lab: Grow Your First Colony

## 1. Description
Petri Lab is a Java console simulation of a bacterial colony living inside a Petri dish. Each `Microbe` manages its own energy, size, metabolism, division, and survival state with strict encapsulation. The `PetriDish` container stores microbes in a fixed-size array and advances the simulation step by step using discrete ticks. During each tick, microbes consume energy to survive, divide when they have enough energy, and can be fed or cleared out once they die.

## 2. How to Compile and Run
From the repository root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests