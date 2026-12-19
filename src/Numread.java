import java.util.*;
public class Numread {
    public static void main(String[] args) {
        System.out.println("Enter:");
        Scanner sc = new Scanner(System.in);
        int sum=0;
        int num=sc.nextInt();
        while(num!=0){
            sum=sum+num;
            num=sc.nextInt();

        }
        System.out.println("Total:"+sum);
    }
}


