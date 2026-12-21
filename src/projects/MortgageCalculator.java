package projects;

import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args) {
        final byte MONTH_IN_YEAR = 12 ;
        final byte PRECENT = 100 ;
        Scanner scan = new Scanner(System.in);
        int Principal = 0;
        float monthlyInterest =0 ;
        int numberofPayment =0;
        while (true){
            IO.print("Principal ($1K - $1m) : ");
            Principal = scan.nextInt();

            if( Principal >= 1000 && Principal <= 1_000_000)
                break;
            IO.print("Enter a value between 1000 and 100000");

        }

        while (true){
            IO.print("Annual Interested Rate : ");
            float annualInterest = scan.nextFloat();
            if (annualInterest >= 1 & annualInterest <= 30){
                monthlyInterest =  annualInterest / PRECENT / MONTH_IN_YEAR;
                break;
            }
            IO.println("Enter value greater than 0 and less than or ");
        }


        while (true){
            IO.print("period (year) : ");
            byte year = scan.nextByte();
            if (year >= 1 & year <= 30){
                numberofPayment = year * MONTH_IN_YEAR;
                break;
            }
            IO.println("Enter value greater than 0 and less than or 30");
        }

        // M = P * r(1+r)^n / ((1+r)^n - 1)
        double mortgage = Principal * (monthlyInterest * Math.pow(1 + monthlyInterest , numberofPayment))
                / (Math.pow(1+ monthlyInterest , numberofPayment) - 1);

        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        IO.print("mortgage :" + mortgageFormatted);
    }
}
