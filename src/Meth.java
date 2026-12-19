public class Meth {


        static int square(int n){
            return n*n;

        }

        static boolean isEven(int n){
            return n%2==0;
        }

        static int toSum(int n) {
            int sum = 0;
            for (int i = 0; i <= n; i++) {
                sum=sum+i;

            }
            return sum;

        }
        public static void main(String[]args){
            System.out.println(square(5));
            System.out.println(isEven(7));
            System.out.println(isEven(10));
            System.out.println(toSum(100));

        }
    }

