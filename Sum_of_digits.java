import java.util.Scanner;
public class Sum_of_digits {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int sum=0;
        System.out.println("enter number:");
        int a=1;
        while(a!=-1){
            sum=sum+a;
            a=sc.nextInt();
        }
        System.err.println("the sum is:"+sum);
    }
}
