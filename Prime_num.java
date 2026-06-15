import java.util.Scanner;
public class Prime_num {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter lower val:");
        int lower=sc.nextInt();
        System.out.println("enter upper val:");
        int upper=sc.nextInt();
        
        for (int i=lower;i<=upper;i++){
            int num=i;
            int count=0;
            for(int j=1;j<=i;j++){
                if(num%i==0){
                    count++;
                }
            }
          if (count==2){
            System.out.println(num);
          }  
            
        }
    }
}
