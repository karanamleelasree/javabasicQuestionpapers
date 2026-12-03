import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Eneter character:");
        char ch =sc.next().charAt(0);
        if(ch=='A'||ch=='I'||ch=='E'||ch=='O'||ch=='U'||ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            System.out.println("the given is character ");
        }
        else{
            System.out.println("not a character");
        }
    }
}
