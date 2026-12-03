package Qp2;
import java.util.Scanner;
public class ProductDigits{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a number:");
int n=sc.nextInt();
n=Math.abs(n);
int product=1;
if(n==0){
product=0;
}
while(n>0){
int digit=n%10;
product=product*digit;
n=n/10;
}
System.out.println("Product of digits = "+product);
}
}
