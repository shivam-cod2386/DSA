import java.util.Scanner;
// class LeftRotateArrayByK{
//     public void RotateByK(int[] arr, int n, int k){
//         k = k%n;
//         int[] temp = new int[k];
//         for(int i = 0; i < k; i++){
//             temp[i] = arr[i];
//         }
//         for(int i = k; i<arr.length; i++){
//             arr[i-k] = arr[i];
//         }
//         for(int i =0; i<temp.length; i++){
//             arr[n-k+i] = temp[i];
//         }
//         System.out.println("The new rotated array will be: ");
//         for(int val : arr){
//             System.out.println(val+" ");
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter array size: ");
//         int n = sc.nextInt();
//         int[] arr = new int [n];
//         System.out.println("Enter array elements: ");
//         for(int i = 0; i<arr.length; i++){
//             arr[i] = sc.nextInt();
//         }
//         System.out.println("Enter value of k: ");
//         int k = sc.nextInt();
//         LeftRotateArrayByK obj = new LeftRotateArrayByK();
//         obj.RotateByK(arr,n,k);

//     }
// }

//METHOD 2
class LeftRotateArrayByK{
    public void RotateByK(int[] arr, int n, int k){

        int temp;
        int i = 0;
        int j = k-1;
        while(i<j){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int val: arr){
            System.out.println(val);
        }
        
        int m = k;
        int p = n-1;
        while(m<p){
            temp = arr[m];
            arr[m] = arr[p];
            arr[p] = temp;
            m++;
            p--;
        }
        for(int val:arr){
            System.out.println(val);
        }
        int l = 0;
        int q = n-1;
        while(l<q){
            temp = arr[l];
            arr[l] = arr[q];
            arr[q] = temp;
            l++;
            q--;
        }
        System.out.println("New Rotated will be: ");
        for(int val:arr){
            System.out.println(val+" ");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the value of k: ");
        int k = sc.nextInt();
        LeftRotateArrayByK obj = new LeftRotateArrayByK();
        obj.RotateByK(arr, n, k);
        sc.close();

    }
}