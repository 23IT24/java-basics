import java.util.Scanner;
public class Friendlypair{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
    int sum1=0;
     for(int i=0;i<num1;i++){
        if(i%num1==0){
            sum1=sum1+i;
        }
     }
     int sum2=0;
     for(int i=0;i<num2;i++){
         if(i%num2==0){
            sum2+=i;
         }
     }

     if((sum1/num1)==(sum2/num2)){
        System.out.println("Friendly pair");
     }

}
}
    
