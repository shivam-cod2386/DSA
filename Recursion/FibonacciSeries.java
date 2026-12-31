import java.util.Scanner;
public class FibonacciSeries {
    public int fibonacci(int n){
        if (n == 0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else{
            return n+fibonacci(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        FibonacciSeries obj = new FibonacciSeries();
        int fib = obj.fibonacci(n);
        System.out.println("The fibonacci of the given number will be: "+fib);
        sc.close();
    }
}
