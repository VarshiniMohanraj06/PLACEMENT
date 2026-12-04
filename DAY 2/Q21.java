import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter length and breadth:");
        int a= sc.nextInt();
        int b= sc.nextInt();
        System.out.println("Area of rectangle:"+ a*b);
        
    }
}