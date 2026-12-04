import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.next();
        char ch = str.charAt(0);
        int a = (int) ch;
        System.out.print(a);      
        
    }
}