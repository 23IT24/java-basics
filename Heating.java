import java.util.Scanner;
public class Heating {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of items:");
        int items=sc.nextInt();
        System.out.println("enter the heattime_per_item");
        float heat_p_i=sc.nextFloat();

        if (items==2){
            double heat_time1=heat_p_i+(heat_p_i/2);
            System.out.print("the recomended heating time:"+heat_time1);
        }else if(items==3){
            double heat_time2=heat_p_i*2;
            System.out.print("the recomended heating time:"+heat_time2);
        }else if(items==1){
           System.out.print("the recomended heating time:"+heat_p_i);    
        }else{
            System.out.println("no of items is more");
        }
    }
}
