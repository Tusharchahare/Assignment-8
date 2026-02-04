Write a program to check if a year is leap year.




  import java.util.Scanner;

public class leapyear {
    public static void main(String[] args) {

        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(" is a leap year: " + year);
        } else {
            System.out.println( " is not a leap year : " + year );
        }

       
    }
}



