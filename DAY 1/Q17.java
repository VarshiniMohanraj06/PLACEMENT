import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string:");
        String str = sc.next();
       char a= str.charAt(0);
        
        System.out.println("\""+a+"\"");
    }
}