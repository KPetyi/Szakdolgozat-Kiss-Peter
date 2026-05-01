import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BenchmarkRunner {

    //Ez a metódus futtatja a mérést és menti az eredményt
    public void meresEsMentes(RandomGenerator generator, String fajlUtvonal, int darab) {
        System.out.println(">>> Mérés indítása: " + generator.getClass().getSimpleName());
        System.out.println("    Generálás folyamatban (" + String.format("%,d", darab) + " db)...");

        // 1. Bemelegítés
        for (int i = 0; i < 20_000; i++) generator.nextLong();

        // 2. Éles mérés
        long start = System.nanoTime();

        long sum = 0;
        for (int i = 0; i < darab; i++) {
            sum += generator.nextLong(); // Itt történik a generálás
        }

        long end = System.nanoTime();

        // 3. Számítás
        double idoMp = (end - start) / 1_000_000_000.0;
        double sebesseg = (darab / idoMp) / 1_000_000.0; // Millió / másodperc

        System.out.println("    KÉSZ! Idő: " + String.format("%.4f", idoMp) + " mp");

        // 4. Mentés a fájlba
        fajlbaIr(fajlUtvonal, generator.getClass().getSimpleName(), darab, idoMp, sebesseg);
    }

    private void fajlbaIr(String utvonal, String nev, int db, double ido, double sebesseg) {
        try (FileWriter fw = new FileWriter(utvonal, true); // true = hozzáfűzés
             PrintWriter pw = new PrintWriter(fw)) {

            String datum = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            pw.printf("[%s]\tAlgoritmus: %-20s\tDarab: %,d\tIdő: %.4fs\tSebesség: %.2f M/s%n",
                    datum, nev, db, ido, sebesseg);

            pw.flush();
            System.out.println(">>> Eredmény sikeresen mentve a fájlba.\n");

        } catch (IOException e) {
            System.err.println("HIBA a fájl írásakor: " + e.getMessage());
        }
    }
}