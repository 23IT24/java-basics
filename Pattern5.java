import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int num = sc.nextInt();
        int temp = 0;
        for (int i = (num / 2) * -1; i <= num / 2; i++) {
            if (i < 0) {
                temp = i * -1;
            } else {
                temp = i;
            }
            for (int j = 1; j <= (num / 2) - temp; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (temp * 2) + 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
