import java.util.Scanner;

public class Array {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("eneter array size:");
        int size = sc.nextInt();
        System.out.println("Enter array:");
        int arr[] = new int[size];
        int sum =0;
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            if(i%2==0){
                sum = sum +arr[i];
            }
        }
        System.out.println("the sum is:"+sum);
    }
}
