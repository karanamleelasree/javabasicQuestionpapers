package Qp2;

import java.util.Scanner;
public class SimpleInterest{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter principal:");
double p=sc.nextDouble();
System.out.println("Enter rate:");
double r=sc.nextDouble();
System.out.println("Enter time:");
double t=sc.nextDouble();
double si=(p*r*t)/100;
double total=p+si;
System.out.println("Simple Interest = "+si);
System.out.println("Total Amount = "+total);
}
}