import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MonteCarlo {

    // A Pí kiszámítását végző metódus
    public double calculatePi(RandomGenerator generator, long iterations) {
        long circleCount = 0;

        for (long i = 0; i < iterations; i++) {
            double x = generator.nextDouble();
            double y = generator.nextDouble();

            double distanceSquared = (x * x) + (y * y);

            if (distanceSquared <= 1.0) {
                circleCount++;
            }
        }

        return 4.0 * circleCount / (double) iterations;
    }

    public static void main(String[] args) {
        MonteCarlo calculator = new MonteCarlo();
        long iterations = 100_000_000; // 100 millió pont

        System.out.println("Monte Carlo Pi Szimuláció (100 millió pont)");
        System.out.println("Elvárt Pi érték: 3.141592653589793\n");

        // Megadunk egy kezdőértéket
        long seed = 12345L;

        RandomGenerator javaRandom = new JavaRandomWrapper(seed);
        long startJava = System.nanoTime();
        double piJava = calculator.calculatePi(javaRandom, iterations);
        long endJava = System.nanoTime();
        double timeJava = (endJava - startJava) / 1_000_000_000.0;

        System.out.println("1. java.util.Random eredménye:");
        System.out.println("   Kiszámolt Pi: " + piJava);
        System.out.println("   Eltérés:      " + Math.abs(Math.PI - piJava));
        System.out.printf("   Futási idő:   %.4f másodperc\n\n", timeJava);

        RandomGenerator xoroRandom = new Xoroshiro128Plus(seed); // Itt a javítás!
        long startXoro = System.nanoTime();
        double piXoro = calculator.calculatePi(xoroRandom, iterations);
        long endXoro = System.nanoTime();
        double timeXoro = (endXoro - startXoro) / 1_000_000_000.0;

        System.out.println("2. Xoroshiro128+ eredménye:");
        System.out.println("   Kiszámolt Pi: " + piXoro);
        System.out.println("   Eltérés:      " + Math.abs(Math.PI - piXoro));
        System.out.printf("   Futási idő:   %.4f másodperc\n", timeXoro);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/montecarlo_eredmenyek.txt"))) {
            writer.write("1. java.util.Random eredménye:\n");
            writer.write("   Kiszámolt Pi: " + piJava + "\n");
            writer.write("   Eltérés:      " + Math.abs(Math.PI - piJava) + "\n");
            writer.write("   Futási idő:   " + timeJava + " másodperc\n\n");

            writer.write("2. Xoroshiro128+ eredménye:\n");
            writer.write("   Kiszámolt Pi: " + piXoro + "\n");
            writer.write("   Eltérés:      " + Math.abs(Math.PI - piXoro) + "\n");
            writer.write("   Futási idő:   " + timeXoro + " másodperc\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}