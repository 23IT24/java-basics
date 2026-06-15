import java.util.Scanner;
public class Num_pattern{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number :");
        int num=sc.nextInt();
        for(int i=1;i<=num;i++){
            int p=1;
            for(int j=1;j<=i;j++){
                System.out.print(p++ +" ");
            }
            System.out.println(" ");
        }
    }
}