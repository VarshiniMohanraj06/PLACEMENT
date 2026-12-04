import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number:");
        int a= sc.nextInt();
        System.out.println((a>0)?"Positive":(a<0)?"Negative":"0");
        
    }
}