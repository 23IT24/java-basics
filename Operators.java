import java.util.Scanner;
public class Operators {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter no_of_students:");
        int no_of_students=sc.nextInt();
        System.out.println("enter no_of_teams:");
        int no_of_teams=sc.nextInt();

        int stu_in_each_team=no_of_students/no_of_teams;
        int remaining_stu=no_of_students%no_of_teams;

        System.out.printf("number of students in each team is"+stu_in_each_team+" and left out students are "+remaining_stu);


       }
}
