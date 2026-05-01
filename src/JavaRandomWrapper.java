import java.util.Random;

public class JavaRandomWrapper extends AbstractGenerator {

    private final Random javaRandom;

    public JavaRandomWrapper(long seed) {
        // Itt hozzuk létre a Java Randomot
        this.javaRandom = new Random(seed);
    }

    @Override
    public void setSeed(long seed) {
        if (javaRandom != null) {
            javaRandom.setSeed(seed);
        }
    }

    @Override
    public long nextLong() {
        // Itt hívjuk meg az eredeti Java függvényt
        return javaRandom.nextLong();
    }
}