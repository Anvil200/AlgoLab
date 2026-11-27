import java.util.Scanner;

public class Diploms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();

        // Идея: l - это мало, r - этого хватит, но возможно много. Стремимся их приблизить
        long l = 0;
        long  r = 1;

        while ((r/w) * (r/h) < n) r *= 2; // Находим верхнюю грань

        while (r - l > 1) {
            long mid = (r + l) / 2;

            if ((mid/w) * (mid/h) >= n) r = mid;
            else l = mid;
        }
        System.out.println(r);
    }
}
