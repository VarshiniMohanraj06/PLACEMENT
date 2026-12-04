import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a:");
        int a= sc.nextInt();
        int tsa= 6*a*a;
        int v= a*a*a;
        int p= 12*a;
        System.out.println(tsa+" "+v+" "+p);
    }
}
