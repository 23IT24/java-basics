import java.util.Scanner;
public class Loopex {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter number:");
        int num=sc.nextInt();
         int i;
        for (i=1;i<=num;i++){   //to print the table of given num until the num ends
             System.out.print(i+"*"+num+"="+i*num+"\n");
        }
    }
}
