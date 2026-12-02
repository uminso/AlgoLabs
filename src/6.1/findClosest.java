public class findClosest {

    public static int findClosest(int[] array, int target) {

        int left = 0;
        int right = array.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        if (left == 0) {
            return array[0];
        }

        if (left == array.length) {
            return array[array.length - 1];
        }

        long leftDistance = Math.abs((long) target - array[left - 1]);
        long rightDistance = Math.abs((long) array[left] - target);

        if (leftDistance <= rightDistance) {
            return array[left - 1];
        } else {
            return array[left];
        }
    }
}