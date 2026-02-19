import java.util.Scanner;

class RectangleArea{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the rectangle :");
        int L = sc.nextInt();
        System.out.println("Enter the width of the rectangle :");
        int W = sc.nextInt();
        int Area = L*W;

        System.out.println("Area of the rectangle is :"+Area);
    }
}