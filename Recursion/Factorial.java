import java.util.Scanner;
class Factorial{
    public int FactorialofN(int n){
        if(n<=0){
            return 1;
        }
        return n*FactorialofN(n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        Factorial obj = new Factorial();
        int factorial = obj.FactorialofN(n);
        System.out.println("The factorial will be: "+factorial );
    }
}
