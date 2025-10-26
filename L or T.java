import java.util.Scanner;

/*
 Simple Leap Year Checker
 Usage:
  - java LeapYearChecker 2020    (use command-line argument)
  - java LeapYearChecker         (will prompt for input)

 A year is a leap year if it is divisible by 4,
  except years divisible by 100 are not leap years
  unless they are also divisible by 400.
*/

class LeapYearChecker {
    public static void main(String[] args) {
        int year = 0;

        if (args.length > 0) {
            try {
                year = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid year: " + args[0]);
                System.exit(1);
            }
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter year: ");
            if (sc.hasNextInt()) {
                year = sc.nextInt();
            } else {
                System.out.println("Invalid input");
                sc.close();
                System.exit(1);
            }
            sc.close();
        }

        boolean isLeap = (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);

        if (isLeap) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}
