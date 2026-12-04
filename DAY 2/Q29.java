mport java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter length and width :");
        int l= sc.nextInt();
        int w= sc.nextInt();
        int p=2*(l+w);
        System.out.println("Perimeter:"+ p);
    }
}
