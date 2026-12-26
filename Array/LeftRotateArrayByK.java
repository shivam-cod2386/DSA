import java.util.Scanner;
class LeftRotateArrayByK{
    public void RotateByK(int[] arr, int n, int k){
        k = k%n;
        int[] temp = new int[k];
        for(int i = 0; i < k; i++){
            temp[i] = arr[i];
        }
        for(int i = k; i<arr.length; i++){
            arr[i-k] = arr[i];
        }
        for(int i =0; i<temp.length; i++){
            arr[n-k+i] = temp[i];
        }
        System.out.println("The new rotated array will be: ");
        for(int val : arr){
            System.out.println(val+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter value of k: ");
        int k = sc.nextInt();
        LeftRotateArrayByK obj = new LeftRotateArrayByK();
        obj.RotateByK(arr,n,k);

    }
}