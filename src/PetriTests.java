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
        // --- NORMAL CASES (4) ---
        Microbe m1 = new Microbe("Bob", "E.coli", 60, 1.5);
        check("Normal: constructor sets fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(15);
        check("Normal: eat increases energy", m1.getEnergy() == 75);

        m1.live(); // metabolism для size 1.5 -> ceil(4.5) = 5; 75 - 5 = 70
        check("Normal: metabolism and live reduce energy", m1.metabolism() == 5 && m1.getEnergy() == 70);

        Microbe parent = new Microbe("Parent", "Coccus", 90, 2.0);
        Microbe child = parent.divide();
        check("Normal: divide splits energy and increments generation",
                child != null && parent.getEnergy() == 45 && child.getEnergy() == 45
                        && child.getGeneration() == 2 && child.getName().equals("Parent-g2"));

        // --- BOUNDARY CASES (4) ---
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("Boundary: energy 0 is alive before live()", zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);
        zeroEnergy.live();
        check("Boundary: live() at energy 0 kills microbe", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe threshold = new Microbe("Edge", "E.coli", 80, 10.0);
        check("Boundary: energy 80 canDivide and max size 10.0",
                threshold.canDivide() && threshold.getSize() == 10.0);

        Microbe capEat = new Microbe("Hungry", "E.coli", 90, 1.0);
        capEat.eat(50);
        check("Boundary: energy is capped at 100", capEat.getEnergy() == 100);

        // --- INVALID CASES (4) ---
        Microbe inv = new Microbe("   ", null, -10, Double.NaN);
        check("Invalid: constructor replaces bad inputs with defaults",
                inv.getName().equals("microbe") && inv.getSpecies().equals("unknown")
                        && inv.getEnergy() == 50 && inv.getSize() == 1.0);

        check("Invalid: setName rejects null/blank and keeps old",
                !inv.setName("") && !inv.setName(null) && inv.getName().equals("microbe"));

        check("Invalid: setSize rejects out-of-range and NaN",
                !inv.setSize(0.4) && !inv.setSize(10.1) && !inv.setSize(Double.NaN) && inv.getSize() == 1.0);

        PetriDish badDish = new PetriDish("", 0);
        badDish.add(new Microbe("A", "S", 2, 1.0)); // умрет на 1 тике
        badDish.add(new Microbe("B", "S", 50, 1.0)); // выживет
        badDish.tick();
        int removed = badDish.removeDead();
        check("Invalid & Dish: default capacity 10 and removeDead shifts array",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10
                        && removed == 1 && badDish.getCount() == 1
                        && badDish.get(0).getName().equals("B") && badDish.get(1) == null);

        // Overflow check on eat
        Microbe overflowTest = new Microbe("BigEat", "E.coli", 50, 1.0);
        overflowTest.eat(Integer.MAX_VALUE);
        check("Invalid/Extreme: eat Integer.MAX_VALUE does not overflow", overflowTest.getEnergy() == 100);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
