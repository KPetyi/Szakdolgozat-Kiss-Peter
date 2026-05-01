public abstract class AbstractGenerator implements RandomGenerator {

    @Override
    public abstract long nextLong();

    @Override
    public abstract void setSeed(long seed);

    @Override
    public int nextInt() {
        return (int) (nextLong() >>> 32);
    }

    @Override
    public double nextDouble() {
        return (nextLong() >>> 11) * 1.1102230246251565e-16;
    }

    @Override
    public boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override
    public int nextInt(int bound) {
        if (bound <= 0) throw new IllegalArgumentException("A bound pozitív kell legyen!");

        if ((bound & -bound) == bound) {
            return (int)((bound * (long)(nextLong() >>> 33)) >> 31);
        }

        long bits, val;
        do {
            bits = nextLong() >>> 1;
            val = bits % bound;
        } while (bits - val + (bound - 1) < 0);

        return (int) val;
    }
}