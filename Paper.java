import java.util.Scanner;
public class Paper {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no_copies:");
		int w=sc.nextInt();
		System.out.println("enter selling price per copy:");
		int x=sc.nextInt();
		System.out.println("enter cost price per copy:");
		int y=sc.nextInt();
		
		int daily=100;
		
		int total_sp=w*x;
		int total_cp=w*y;
		int profit=(total_sp-total_cp)-daily;
		
		System.out.printf("the profit is:"+profit);

	}

}

