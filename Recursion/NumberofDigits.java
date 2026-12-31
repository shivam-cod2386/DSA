import java.util.Scanner;
public class NumberofDigits {
    public int Solution(int n){
        if(n<10){
            return 1;
        }
        return 1 + Solution(n/10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        NumberofDigits obj = new NumberofDigits();
        int res = obj.Solution(n);
        System.out.println("The number of digits in n are: "+res);
        sc.close();
    }
}
