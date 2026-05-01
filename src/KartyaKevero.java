import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class KartyaKevero {
    public static void shuffleDeck(int[] deck, RandomGenerator generator) {
        for (int i = deck.length - 1; i > 0; i--) {
            int randomIndex = generator.nextInt(i + 1);
            int temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    // Érintetlen 52 lapos pakli létrehozására
    public static int[] createNewDeck() {
        int[] deck = new int[52];
        for (int i = 0; i < 52; i++) {
            deck[i] = i; // A kártyákat 0-tól 51-ig számozzuk
        }
        return deck;
    }

    // A mérést végző főprogram
    public static void main(String[] args) {
        RandomGenerator javaRandom = new JavaRandomWrapper(12345L);
        RandomGenerator xoroshiro = new Xoroshiro128Plus(12345L);

        int iterations = 10_000_000; // 10 millió keverés
        int[] deck = createNewDeck();

        StringBuilder eredmenyek = new StringBuilder();
        eredmenyek.append("Kártyakeverés teszt indítása (").append(iterations).append(")...\n\n");

        System.out.print(eredmenyek.toString());

        long startJava = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            shuffleDeck(deck, javaRandom);
        }
        long endJava = System.nanoTime();
        double timeJava = (endJava - startJava) / 1_000_000_000.0;

        String javaSzoveg = "java.util.Random keverési idő: " + timeJava + " másodperc\n";
        eredmenyek.append(javaSzoveg);
        System.out.print(javaSzoveg);

        long startXoro = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            shuffleDeck(deck, xoroshiro);
        }
        long endXoro = System.nanoTime();
        double timeXoro = (endXoro - startXoro) / 1_000_000_000.0;

        String xoroSzoveg = "Xoroshiro128+ keverési idő:    " + timeXoro + " másodperc\n";
        eredmenyek.append(xoroSzoveg);
        System.out.print(xoroSzoveg);

        // Eredmények fájlba mentése
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/keveres_eredmenyek.txt"))) {
            writer.write(eredmenyek.toString());
            System.out.println("\nAz eredmények sikeresen mentve a 'keveres_eredmenyek.txt' fájlba.");
        } catch (IOException e) {
            System.err.println("\nHiba történt a fájl mentése során: " + e.getMessage());
        }
    }
}