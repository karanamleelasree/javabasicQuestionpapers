package Qp3;

import java.util.Scanner;

public class CountLogic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        n=Math.abs(n);
        int Count =0;
        if(n==0){
            Count=1;
        }
        while(n>0){
            Count++;
            n=n/10;
        }
        System.out.println("Number of digits="+Count);
    }
}
