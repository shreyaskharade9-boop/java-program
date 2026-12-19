import java.util.*;
public class Table {
    public static void main(String[]args){
        System.out.println("Enter Num for TAble");
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(num+"*"+i+"="+num*i);

        }

    }
}
