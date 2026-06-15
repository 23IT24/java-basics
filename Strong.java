import java.util.Scanner;
public class Strong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        
        int temp=num;
        int sum=0;
        while(temp>0){
            temp=num%10;
            int fact=1;
            for(int i=1;i<=temp;i++){
                fact=fact*i;
            }
            sum=sum+fact;
            temp=temp/10;

        }
        if(sum==num){
            System.out.println("strong number");
        }else{
            System.out.println("not a strong number");
        }
    }
}
