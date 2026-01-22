import java.util.Scanner;

public class gcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second number: ");
        int b = sc.nextInt();
        int num=gcd(a, b);
        System.out.println(num);
    }
    public  static int gcd(int a,int b){
        if(a==0) return b;
        return gcd(b%a,a);
    }
}
