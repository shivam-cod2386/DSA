import java.util.Scanner;
public class OnetoN {
    public void printOneToN(int n){
        if(n < 1){
            return;
        }
        printOneToN(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        OnetoN obj = new OnetoN();
        obj.printOneToN(n);
        sc.close();
    }
}
