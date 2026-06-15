import java.util.Scanner;
public class Midpoint {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the x1:");
        int x1=sc.nextInt();
        System.out.println("enter the y1:");
        int y1=sc.nextInt();
        System.out.println("enter the x2:");
        int x2=sc.nextInt();
        System.out.println("enter the y2:");
        int y2=sc.nextInt();

        int midpoint1=(x1+x2)/2;
        int midpoint2=(y1+y2)/2;

        System.out.println(midpoint1+","+midpoint2);
    }
}
