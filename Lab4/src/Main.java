import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MinStack<Integer> st = new MinStackImpl();
        while (scanner.hasNext()) {
            String command = scanner.next();
            if (command.equals("push")) {
                int num = scanner.nextInt();
                System.out.println(num);
                st.push(num);
            } else if (command.equals("pop")) {
                System.out.println(st.pop());
            } else if (command.equals("top")) {
                System.out.println(st.top());
            } else if (command.equals("min")) {
                System.out.println(st.min());
            } else break;
        }
    }
}
