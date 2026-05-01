public interface RandomGenerator {
    void setSeed(long seed);
    long nextLong();
    int nextInt();
    int nextInt(int bound);
    double nextDouble();
    boolean nextBoolean();
}