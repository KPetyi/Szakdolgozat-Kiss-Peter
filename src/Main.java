public class Main {
    public static void main(String[] args) {

        String szamokFajl = "C:\\Users\\User\\IdeaProjectss\\RandomNumberGenerator\\src\\generaltszamok";

        String meresFajl = "C:\\Users\\User\\IdeaProjectss\\RandomNumberGenerator\\src\\meresi_eredmenyek";

        System.out.println("  RNG generátor és összehasonlító  ");

        RandomGenerator myGen = new Xoroshiro128Plus(System.currentTimeMillis());
        RandomGenerator javaGen = new JavaRandomWrapper(System.currentTimeMillis());

        NumberSaver saver = new NumberSaver();
        BenchmarkRunner runner = new BenchmarkRunner();

        System.out.println("  Fájl generálása");
        saver.szamokMentese(myGen, szamokFajl, 100_000);
        System.out.println("    (A Java Random számait NEM mentettük le.)");

        System.out.println("  Sebességmérés indulása (100 millió generálás)");

        System.out.println("\n[1. Versenyző] Xoroshiro128+:");
        runner.meresEsMentes(myGen, meresFajl, 100_000_000);

        System.out.println("\n[2. Versenyző] Java Random:");
        runner.meresEsMentes(javaGen, meresFajl, 100_000_000);

        System.out.println("  Kész a teszt  ");
    }
}