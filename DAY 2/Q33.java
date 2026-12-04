import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter length,breadth,height:");
        int l= sc.nextInt();
        int b= sc.nextInt();
        int h= sc.nextInt();
        int tsa=2*(l*b+b*h+h*l);
        int v=l*b*h ;
        System.out.println(tsa+" "+v);
    }
}