import java.util.Scanner;
class FirstIndex{
    public int Search(int n, int[] arr, int x){
        n = 0;
        if(n==arr.length){
            return -1;
        }
        if(arr[n] == x){
            return n;
        }
        return Search(n+1, arr, x);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter element to search: ");
        int x = sc.nextInt();
        FirstIndex obj = new FirstIndex();
        System.out.println(obj.Search(n, arr, x));

    }
}