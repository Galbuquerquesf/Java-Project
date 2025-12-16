import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {

        int n = 0;
        int f = 1;
        int s;
        int fim = 0;
        int r;

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas repetições você quer?: ");
        r = sc.nextInt();

        while (fim < r) {
            s = n + f;
            System.out.println(s);
            n = f;
            f = s;
            fim++;
        }

        sc.close();
    }
}
