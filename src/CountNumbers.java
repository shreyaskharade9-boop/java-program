import java.util.*;
public class CountNumbers {
    public static void main(String[]args){
        System.out.println("Enter num:");
        Scanner sc=new Scanner(System.in);
        int count=0;
        int num=sc.nextInt();
        while( num < 0){
            System.out.println("Numbers:"+num);
            num=sc.nextInt();
            count++;
        }
           System.out.println("Count of NUM:"+count);
    }

}
