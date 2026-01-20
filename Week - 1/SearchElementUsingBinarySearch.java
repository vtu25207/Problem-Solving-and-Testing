import java.util.Scanner;
class SearchElementUsingBinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter sorted elements:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter element to search: ");
        int element = sc.nextInt();
        int low = 0, high = n - 1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(arr[mid] == element){
                System.out.println("Element found at index " + mid);
                return;
            }else if(element < arr[mid]){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        System.out.println("Element not found");
    }
}
