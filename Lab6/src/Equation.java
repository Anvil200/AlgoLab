import java.util.Scanner;

import java.lang.Math;

public class Equation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();

        // Посмотрел функцию в geogebra, она монотонная, при заданных a левая граница не меньше 0
        double l = 0;
        double r = 1;
        double flex = 0.00000001;

        while (expression(r) < a) r *= 2;

        while (r - l > flex) {
            double mid = (r + l) / 2;
            if (expression(mid) > a) r = mid;
            else l = mid;
        }
        System.out.println(r);
    }

    public static double expression(double x) {
        return x * x - x + Math.sqrt(x);
    }
}
