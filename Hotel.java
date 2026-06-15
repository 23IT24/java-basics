
import java.util.Scanner;
public class Hotel {
    public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         System.out.println("enter month in number:");
         int month=sc.nextInt();
         System.out.println("enter rent per day:");
         int rent_p_d=sc.nextInt();
         System.out.println("enter no of days you stay:");
         int no_stayday=sc.nextInt();
   
         if(month==4||month==5||month==6||month==11||month==12){
            double new_rent=rent_p_d*1.2;//20%    //new_rent=(rent_p_d/100)*20
            double hotel_tarrif= new_rent*no_stayday;
            System.out.print("hotal_tarrif:"+hotel_tarrif);
         }else{
            float hotel_tarrif2=rent_p_d*no_stayday;
            System.out.println("hotal tarrif is:"+hotel_tarrif2);
         }
    }
}
