import java.util.Scanner;
public class SumofElements {
    public int Sum(int n, int[] arr){
        if (n==0){
            return 0;
        }
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        SumofElements obj = new SumofElements();
        System.out.println("The sum of array elements is: "+obj.Sum(n,arr));
        sc.close();
    }
}
