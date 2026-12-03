public class Equation {

    public static double Equation(double a) {

        double left = 1;
        double right = Math.sqrt(a) + 1;

        while (right - left > 0.0000001) {

            double mid = (left + right) / 2;

            double result = mid * mid - mid + Math.sqrt(mid);

            if (result < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        return (left + right) / 2;
    }
}
