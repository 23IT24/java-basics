import java.util.Scanner;
public class Discount {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter item1 price :");
        float item1=sc.nextFloat();
        System.out.println("enter item2 price :");
        float item2=sc.nextFloat();
        System.out.println("enter discount  :");
        int discount=sc.nextInt();

        float total=item1+item2;
        float amount_saved=(total*discount)/100;
        float discount_price=total-amount_saved;

        System.out.println("total amount is:"+total);
        System.out.println("discounted price is:"+discount_price);
        System.out.println("amount saved:"+amount_saved);
    
    } 
}
