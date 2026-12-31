import java.util.Scanner;

public class Searchx {
     public int  findx(int n, int[] arr, int x){
        for(int i = 0; i<arr.length; i++){
            if(arr[i]== x){
                return i;
            }
            }
            return -1;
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

        Searchx obj = new Searchx();
        System.out.println(obj.findx(n, arr, x)); 
        
        sc.close();
    }
}
