import java.util.Scanner;

public class Treasure{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int last=num%10;
        int first=num/1000;
        System.out.println(first+last);
    }
}