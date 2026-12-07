public class PrefixSums {
    private int[] prefix;

    public PrefixSums(int[] a) {
        prefix = new int[a.length + 1];

        for (int i = 0; i < a.length; i++) {
            prefix[i + 1] = prefix[i] + a[i];
        }
    }

    public int sum(int i, int j) {
        return prefix[j + 1] - prefix[i];
    }
}
