public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // --- NORMAL CASES ---
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 2.0);
        check("Normal constructor fields",
                m1.getName().equals("Alpha") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 2.0 && m1.isAlive());

        check("Metabolism calculation (size 2.0 -> 6)", m1.metabolism() == 6);

        m1.eat(25);
        check("Eat increases energy (60 + 25 = 85)", m1.getEnergy() == 85 && m1.canDivide());

        Microbe d1 = m1.divide();
        check("Divide splits energy and increments generation",
                d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42
                        && d1.getGeneration() == 2 && d1.getName().equals("Alpha-g2"));

        PetriDish dish = new PetriDish("Lab1", 5);
        dish.add(m1);
        dish.add(d1);
        check("Strongest and averageEnergy work on living microbes",
                dish.strongest() == m1 && Math.abs(dish.averageEnergy() - 42.0) < 0.001);

        // --- BOUNDARY CASES ---
        Microbe zeroEnergy = new Microbe("Zero", "Coccus", 0, 0.5);
        check("Boundary energy 0 and size 0.5 are valid and alive",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.getSize() == 0.5 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("Microbe with 0 energy dies on first live()",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe maxBoundary = new Microbe("Max", "Coccus", 100, 10.0);
        check("Boundary energy 100 and size 10.0 are valid",
                maxBoundary.getEnergy() == 100 && maxBoundary.getSize() == 10.0);

        Microbe capTest = new Microbe("Cap", "Coccus", 90, 1.0);
        capTest.eat(Integer.MAX_VALUE);
        check("Eat caps at 100 without int overflow", capTest.getEnergy() == 100);

        Microbe exactDivide = new Microbe("Edge80", "Coccus", 80, 1.0);
        check("Boundary energy 80 canDivide is true", exactDivide.canDivide());
        exactDivide.live();
        check("Energy 77 after live() cannot divide", !exactDivide.canDivide());

        // --- INVALID CASES ---
        Microbe invalid = new Microbe("   ", null, -10, 15.0);
        check("Invalid constructor args fallback to defaults",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("setName rejects null and blank",
                !invalid.setName(null) && !invalid.setName("  ") && invalid.getName().equals("microbe"));

        check("setSize rejects out-of-range and NaN",
                !invalid.setSize(0.49) && !invalid.setSize(10.01) && !invalid.setSize(Double.NaN)
                        && invalid.getSize() == 1.0);

        check("Dead microbe cannot eat or divide",
                !zeroEnergy.eat(10) && zeroEnergy.divide() == null);

        PetriDish smallDish = new PetriDish("", 0);
        for (int i = 0; i < 10; i++) {
            smallDish.add(new Microbe("M" + i, "S"));
        }
        check("Full dish rejects 11th microbe and null",
                !smallDish.add(new Microbe("Extra", "S")) && !smallDish.add(null)
                        && smallDish.getCapacity() == 10);

        System.out.println("\nSummary: passed = " + passed + ", failed = " + failed);
    }
}