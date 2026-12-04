import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter radius:");
        int r= sc.nextInt();
        double pie= 3.14;
        System.out.println("Area of circle:"+ pie*r*r );
        
    }
}