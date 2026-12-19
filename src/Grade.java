import java.util.*;
public class Grade {
    public static void main(String[]args){
        System.out.println("Enter mark:");
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        if(m>=80){
            System.out.println("A");
        }
        else if(m>=60){
            System.out.println("B");
        }else if(m>=35){
            System.out.println("C");
        }
        else{
            System.out.println("F");
        }
    }
}
