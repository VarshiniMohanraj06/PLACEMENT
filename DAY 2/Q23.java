import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter base and height:");
        int b= sc.nextInt();
        int h= sc.nextInt();
        System.out.println("Area of triangle:"+ 0.5*b*h);
        
    }
}