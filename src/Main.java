public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(invalid);
        dish.add(new Microbe("Zhanarbek", "E.coli", 75, 1.0));
        dish.add(new Microbe("Titan", "Bacillus", 65, 3.5));
        dish.add(new Microbe("Spark", "E.coli", 85, 0.8));
        dish.add(new Microbe("Goliath", "Staph", 40, 4.0));
        dish.add(new Microbe("Tiny", "Bacillus"));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(25);
            }
            int born = dish.tick();
            System.out.println("--- Tick " + t + " (daughters born: " + born + ") ---");
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Cleaned up dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== FINAL STATE ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}