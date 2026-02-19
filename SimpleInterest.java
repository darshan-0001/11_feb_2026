import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle : ");
        int P = sc.nextInt();
        System.out.println("Enter the rate : ");
        int R = sc.nextInt();
        System.out.println("Enter the time : ");
        int T = sc.nextInt();
        int si = (P*R*T)/100;
        System.out.println("Simple interest is : "+si);
    }
}
