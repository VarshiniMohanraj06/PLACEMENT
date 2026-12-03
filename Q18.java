import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a day:");
        int day = sc.nextInt();
        System.out.println("Enter a month:");
        int month= sc.nextInt();
        System.out.println("Enter a year:");
        int year = sc.nextInt();
        
        System.out.printf("%02d/%02d/%4d",day,month,year);
    }
}