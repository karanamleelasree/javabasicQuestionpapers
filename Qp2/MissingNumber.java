package Qp2;

import java.util.Scanner;
public class MissingNumber{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter array size:");
int n=sc.nextInt();
int arr[]=new int[n];
int sum=0;
System.out.println("Enter array elements:");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
sum=sum+arr[i];
}
int N=n+1;
int expectedSum=N*(N+1)/2;
int missing=expectedSum-sum;
System.out.println("Missing Number = "+missing);
}
}