public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe:");
        System.out.println("  " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(invalid);
        dish.add(new Microbe("Abdrakhman", "E.coli", 75, 1.0));
        dish.add(new Microbe("Titan", "Bacillus", 60, 4.5));
        dish.add(new Microbe("Tiny", "E.coli", 55, 0.5));
        dish.add(new Microbe("Alpha", "Streptococcus", 82, 1.2));
        dish.add(new Microbe("Beta", "Bacillus", 40, 2.0));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(20);
            }

            int daughtersBorn = dish.tick();
            System.out.println("=== Tick " + t + " (daughters born: " + daughtersBorn + ") ===");
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== FINAL RESULTS ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
