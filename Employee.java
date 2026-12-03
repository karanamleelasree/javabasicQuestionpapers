import java.util.Scanner;

public class Employee {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter hours:");
    int hours = sc.nextInt();
    int wh = 40;
    int rp = 200;
    int op = 300;
    int rem = hours - 40;
    int overtime = 0;
    if(wh>0){
        overtime = wh * rp +rem*op;
    }
    System.out.println("the employee overtime is:"+overtime);
}
}
