import java.util.Scanner;
public class Num_pattern2{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number :");
        int num=sc.nextInt();
        for(int i=1;i<=num;i++){
            int p=1;
            for(int j=1;j<=num;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(p++ +" ");
            }
            System.out.println(" ");
        }
    }
}
