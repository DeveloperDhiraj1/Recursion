import java.util.Scanner;

public class NthFibonaci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth Fibonacci number: ");
        int n = sc.nextInt();
        int n1=fabonaci(n);
        System.out.println(n1);

    }
    public static int fabonaci(int n){
        if(n==1|| n==0) return n;
        return fabonaci(n-1)+fabonaci(n-2);
    }
}