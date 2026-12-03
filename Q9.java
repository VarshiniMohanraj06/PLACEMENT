import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a  number:");
        String a= sc.nextLine();
        System.out.print(Integer.parseInt(a,16));
    }
}

