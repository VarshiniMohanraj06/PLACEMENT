import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter radius:");
        int r= sc.nextInt();
        double pie= 3.14;
        double tsa=4*pie*r*r;
        double v= (4/3)*pie*r*r*r;
        System.out.println(tsa+" "+v);
    }
}