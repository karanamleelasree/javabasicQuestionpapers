import java.util.Scanner;

class SellingPrice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter cost price:");
        int cp = sc.nextInt();
        System.out.println("Eneter profit percent:");
        int pp = sc.nextInt();
        int percent = (cp * pp) / 100;
        double sp = cp + percent;
        System.out.println("SellingPrice is:"+sp);
    }
}