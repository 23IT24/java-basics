import java.util.Scanner;
public class Pattern7 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int n=sc.nextInt();

        for(int i=(n-1)*-1;i<=n-1;i++){
            if(i==-i){
                i=i*-1;
            }
            for(int j=n-(i+1);j<=i;j++){
                for(int k=n-j;k<=i;k++){
                  System.out.print("*");
            }
            System.out.print(" ");
            }
            System.out.println();
            
        }
    }
}
