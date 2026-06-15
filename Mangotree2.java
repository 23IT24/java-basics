import java.util.Scanner;
public class Mangotree2{
    public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       int rows=sc.nextInt();
       int cols=sc.nextInt();
       int tree_num=sc.nextInt();

      if((tree_num>((cols/2)*rows))&&(tree_num<=((cols/2)+1)*rows)){
         System.out.println("this is a mango tree");
      }else if((tree_num%rows)==(rows/2)+1){
        System.out.println("This is a mango tree");
      }else{
        System.out.println("this is not a mango tree");
      }

    }
}
