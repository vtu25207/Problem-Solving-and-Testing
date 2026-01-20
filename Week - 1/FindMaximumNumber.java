import java.util.Scanner;
class FindMaximumNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        int maxNum = arr[0];
        for(int i = 1; i < n; i++){
            if (arr[i] > maxNum)
                maxNum = arr[i];
        }
        System.out.println("Maximum element is " + maxNum);
    }
}
