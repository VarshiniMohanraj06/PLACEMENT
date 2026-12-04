import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number:");
        int a= sc.nextInt();
        System.out.println((a&a-1)==0);
        
    }
}