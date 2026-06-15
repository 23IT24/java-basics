import java.util.Scanner;
public class Trees {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of rows:");
        int rows=sc.nextInt();
        System.out.println("enter no of columns:");
        int columns=sc.nextInt();
        System.out.println("enter number of the tree:");
        int num_of_tree=sc.nextInt();

        int total=columns*rows;
        int last_val=total-rows;//last column's ending index
        int initial=last_val-rows;//starting index of the last column
         if(num_of_tree>rows&&num_of_tree<=rows*2){
             System.out.println("it is a mango tree");
         }else if(num_of_tree<=last_val&& num_of_tree>initial) {
            System.out.println("it is a mango tree");
         } else{
            System.out.println("it is not a mango tree");
         }     


    }
}
