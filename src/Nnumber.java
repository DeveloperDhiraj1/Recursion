import java.util.Scanner;

public class Nnumber{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=input.nextInt();
        number(1,n);

    }
    public static void number(int x,int n){
        if(x>n) return;
        System.out.print(x+" ");
        number(x+1,n);
    }
}