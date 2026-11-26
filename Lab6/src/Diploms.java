import java.util.Scanner;

public class Diploms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();

        int l = 1;
        int r = 1;

        while ((r/w) * (r/h) < n) r *= 2; // Находим верхнюю грань

        while (r > l) {
            int mid = (r + l) / 2;

            if ((mid/w) * (mid/h) > n) r = mid; // r = mid - 1 может не быть верхней гранью
            else if ((mid/w) * (mid/h) < n) l = mid+1; // l = mid точно мало
            else { // лучше уже не будет
                r = mid;
                break;
            }
        }
        System.out.println(r);
    }
}
