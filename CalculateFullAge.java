/*

Q: Create a program that asks a user for their birthdate ( YYYY-MM-DD ) and
calculates their exact age in years, months, and days.

*/

import java.time.LocalDate;
import java.util.Scanner;

class CalculateFullAge {
    public static void main(String[] args) {
        // Getting input
        System.out.print("Input DOB (YYYY-MM-DD): ");
        Scanner in = new Scanner(System.in);
        String inputDate =  in.nextLine();
        in.close();

        // Grabbin the year, month and days from input
        String[] date = inputDate.split("-");

        int year = Integer.valueOf(date[0]);
        int month = Integer.valueOf(date[1]);
        int day = Integer.valueOf(date[2]);

        // Getting today's date and calculating the diff
        LocalDate today = LocalDate.now();
        // System.out.println(today);

        int yDiff = today.getYear() - year;
        int mDiff = today.getMonthValue() - month;
        int dDiff = today.getDayOfMonth() - day;

        // years diff will always be +ve   , if it is -ve means input was wrong
        if (yDiff < 0) {
            System.out.println("Invalid DOB! Try again!");
            return;
        }
        
        // If month diff is negative -> borrow year and add 12 months
        if (mDiff < 0) {
            mDiff += 12;
            yDiff--;
        }

        // If days diff is negative then borrow days from prev month of current date and add those days
        if (dDiff < 0) {
            int prevMonthDays = today.minusMonths(1).lengthOfMonth();
            dDiff += prevMonthDays;
            mDiff--;
            // If by adjusting month for days, month itself goes -ve, adjust it again the same way as month is adjusted before
            if (mDiff < 0) {
                yDiff--;
                mDiff+=12;
            }
        }
        System.out.println("You are  " + yDiff + " years " + mDiff + " months and " + dDiff + " days old.");

    }
}