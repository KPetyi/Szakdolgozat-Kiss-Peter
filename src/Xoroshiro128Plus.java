public class Xoroshiro128Plus extends AbstractGenerator {

    private long state0;
    private long state1;

    public Xoroshiro128Plus(long seed) {
        setSeed(seed);
    }

    @Override
    public void setSeed(long seed) {
        long z = (seed + 0x9E3779B97F4A7C15L);
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        this.state0 = z ^ (z >>> 31);

        z = (state0 + 0x9E3779B97F4A7C15L);
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        this.state1 = z ^ (z >>> 31);
    }

    @Override
    public long nextLong() {
        final long s0 = state0;
        long s1 = state1;

        final long result = s0 + s1;

        s1 ^= s0;

        state0 = Long.rotateLeft(s0, 24) ^ s1 ^ (s1 << 16);
        state1 = Long.rotateLeft(s1, 37);

        return result;
    }
}