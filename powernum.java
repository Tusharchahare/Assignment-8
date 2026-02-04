Write a program to calculate power of a number.




import java.util.Scanner;


public class powerNum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a num  :");
        int n = sc.nextInt();
        System.out.println("enter a power : ");
        int a = sc.nextInt();


       int pow = (int) Math.pow(n, a);

        System.out.println("power of number is :" +pow);

    }

}
