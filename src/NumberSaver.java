import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class NumberSaver {

    public void szamokMentese(RandomGenerator rng, String fajlUtvonal, int darab) {
        System.out.println("  Fájl generálása indul: " + fajlUtvonal);
        System.out.println("  Generálás folyamatban (" + darab + " db)...");

        // A BufferedWriter használata fontos a sebesség miatt
        try (FileWriter fw = new FileWriter(fajlUtvonal);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter pw = new PrintWriter(bw)) {

            for (int i = 0; i < darab; i++) {
                // Legeneráljuk a számot és kiírjuk egy új sorba
                long szam = rng.nextLong();
                pw.println(szam);
            }

            System.out.println("  Kész a számok elmentve.");

        } catch (IOException e) {
            System.err.println("Hiba történt a fájl írásakor: " + e.getMessage());
        }
    }
}