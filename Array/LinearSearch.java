import java.util.Scanner;

public class LinearSearch {
    public boolean  findx(int n, int[] arr, int x){
        for(int i = 0; i<arr.length; i++){
            if(arr[i]== x){
                return true;
            }
            }
            return false;
        }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        System.out.println("Enter array elements: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element you want to search: ");
        int x = sc.nextInt();

        LinearSearch obj = new LinearSearch();
        boolean value = obj.findx(n, arr, x);
        if(value == true){
            System.out.println("The element is present in array.");
        }
        else{
            System.out.println("The element is NOT present in the array.");
        }
        sc.close();
    }
}
