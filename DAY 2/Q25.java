import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter spped and time:");
        int s= sc.nextInt();
         int t= sc.nextInt();
        System.out.println("Distance:"+ s*t);
        
    }
}