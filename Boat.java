import java.util.Scanner;
public class Boat {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the weight that the boat can handle:");
		int boat_han_weight=sc.nextInt();
		System.out.println("enter no.of.adults");
		int adults=sc.nextInt();
		System.out.println("enter no.of.children:");
		int children=sc.nextInt();
		int weight_of_adults=adults*75;
		int weight_of_child=children*50;
		
		if((weight_of_adults+weight_of_child)<=boat_han_weight) {
			System.out.println("Boat is stable");
		}
		else {
			System.out.println("Boat is not stable");
		}
	}

}