public class KeyGenerator {

    private final RandomGenerator rng;

    // Kívülről kapja meg a generátort
    public KeyGenerator(RandomGenerator rng) {
        this.rng = rng;
    }

    public String generateSessionKey() {
        // Generálunk 4 darab 32 bites blokkot
        int part1 = rng.nextInt();
        int part2 = rng.nextInt();
        int part3 = rng.nextInt();
        int part4 = rng.nextInt();

        // 8 karakter hosszú Hex kód, 0-val feltöltve
        return String.format("%08X-%08X-%08X-%08X", part1, part2, part3, part4);
    }

    public String generateLicenseKey() {
        int part1 = rng.nextInt(0xFFFF); // 16 bit (0-65535)
        int part2 = rng.nextInt(0xFFFF);
        int part3 = rng.nextInt(0xFFFF);

        return String.format("%04X-%04X-%04X", part1, part2, part3);
    }
}