import java.util.Scanner;

public class FirstAndLast {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("eneter a number:");
        int a =sc.nextInt();
        int rev = 0;
        int lastno = a%10;
        System.out.println("Last digit is:"+lastno);
        while(a>0){
            int d=a%10;
            rev = rev *10+d;
            a= a / 10;
        }
        int firstno = rev % 10;
        System.out.println("First no :"+firstno);


    }
}
