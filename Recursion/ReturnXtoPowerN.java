import java.util.Scanner;
public class ReturnXtoPowerN {
    public int XtoPowerN(int x, int n){
        if(n==0){
            return 0;
        }
        else if(n==1){
            return x;
        }
        else{
            return x*XtoPowerN(x, n-1);
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x: ");
        int x = sc.nextInt();
        System.out.println("Enter the value of Power of x: ");
        int n = sc.nextInt();
        ReturnXtoPowerN obj = new ReturnXtoPowerN();
        int value = obj.XtoPowerN(x,n);
        System.out.println("The answer is: "+ value);
        sc.close();
    }
}
