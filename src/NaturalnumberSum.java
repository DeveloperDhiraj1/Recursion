import java.util.Scanner;

public class NaturalnumberSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int num=number(n);
        System.out.println(num);
    }
    public  static int number(int n){
        if(n==0){
            return 0;
        }

        return n+number(n-1);
    }
}
