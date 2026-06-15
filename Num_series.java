import java.util.Scanner;
public class Num_series {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter num:");
       int num = sc.nextInt();
       System.out.println("enter the term:");
       int term = sc.nextInt();
       
       for(int i =0;i<num;i++){
        term = term + (i*i);
        System.out.println(term);
       }
    }
}
