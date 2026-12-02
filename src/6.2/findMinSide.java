public class findMinSide {

    public static long findMinSide(long n, long w, long h) {

        long left = Math.max(w, h);
        long right = Math.max(w, h) * n;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long a = mid / w;
            long b = mid / h;

            if (a >= (n + b - 1) / b) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}