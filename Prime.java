import java.util.Scanner;
public class Prime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        for (int num= num1; num <= num2; num++) {
            if (num == 1) {
                System.out.println(num + " is not prime");
            } else {
                boolean isPrime = true;
                for (int i = 2; i < num; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime && num > 1) {
                    System.out.println(num );
            }
            }
        }

}
}
