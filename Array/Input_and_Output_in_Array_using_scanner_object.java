import java.util.*;
public class Input_and_Output_in_Array_using_scanner_object{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks[]=new int[100];
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();
        System.out.println("Physics:- "+marks[2]);
        System.out.println("Chemistry:- "+marks[1]);
        System.out.println("Maths:- "+marks[0]);
        int percentage=(marks[0]+marks[1]+marks[2])/3;
        System.out.println("Total Percentage:-"+percentage+"%");
    }
}
