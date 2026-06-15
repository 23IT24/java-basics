import java.util.Scanner;
public class Discount2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        float item1=sc.nextFloat();
        float item2=sc.nextFloat();
        int discount= sc.nextInt();

        float total= item1+item2;
        float discount_amount= (total*discount)/100;
        float amount_saved=total-discount_amount;

        System.out.println(total);
        System.out.println(amount_saved);
        System.out.println(discount_amount);

        sc.close();

    }
}
