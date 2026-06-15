import java.util.Scanner;
public class Pattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int num = sc.nextInt();

        for (int i = num; i>=2; i--) {
            for (int j = 0; j<=2 ; j++) {
                System.out.print(" ");
            }
            for (int k = 3; k >=1; k--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
