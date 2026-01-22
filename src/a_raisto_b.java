import java.util.Scanner;
public class a_raisto_b {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int a=sc.nextInt();
        System.out.println("enter a number");
        int b=sc.nextInt();
        System.out.print("solution="+pow(a,b));

    }
    public static int pow(int a,int b){
        if(b==0) return 1;
        if(b==1) return a;
        return a*pow(a,b-1);
    }
}
