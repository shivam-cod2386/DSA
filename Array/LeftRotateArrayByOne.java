import java.util.Scanner;

class LeftRotateArrayByOne{
  public void RotateArryByOne(int[] arr, int n){
    int temp = arr[0];
    for(int i = 1; i<arr.length; i++){
      arr[i-1] = arr[i];
    }
    arr[n-1] = temp;
    System.out.print("The new Rotated array will be: ");
    for(int val:arr){
      System.out.print(val + " ");
    }
  }
   public static void main(String[] args){
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size: ");
    int n = sc.nextInt();
    int[] arr = new int[n];
    
    
    System.out.println("Enter array elements: ");
    for(int i = 0; i < arr.length; i++){
      arr[i] = sc.nextInt();
    }
    LeftRotateArrayByOne obj = new LeftRotateArrayByOne();
    obj.RotateArryByOne(arr, n);
    sc.close();
    
    
  }
  
}
