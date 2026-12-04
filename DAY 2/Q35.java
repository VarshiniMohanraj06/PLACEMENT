import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter radius and height:");
        int r= sc.nextInt();
        int h= sc.nextInt();
        double pie= 3.14;
        double tsa=2*pie*r*(r+h);
        double v=pie*r*r*h;
        System.out.println(tsa+" "+v);
    }
}