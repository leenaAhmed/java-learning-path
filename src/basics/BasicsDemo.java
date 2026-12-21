package basics;

import java.util.Scanner;
import java.util.Random;

public class BasicsDemo {
    public static void main(String[] args){
        // primitive data type
        int age = 25;
        double distance = 3.5;
        char grade = 'a';
        char currency = '$';
        boolean isStudent = true;

        // reference data type
        String name = "lina";

        // scanner
        Scanner scanner = new Scanner(System.in);
        IO.print("Enter Your Name : ");
        String fullName = scanner.nextLine();
        //    IO.print("are you student ");
        //         scanner.nextBoolean();
        IO.print("Hello " + fullName);
        //         scanner.close();


        if(age >= 30){
            IO.println("it's okay pass");
        }else {
            IO.println("no");
        }

        Random random =  new Random();
        int number;
        number= random.nextInt(1, 7);
        IO.println(number);

        IO.println(Math.PI);
        IO.println(Math.pow(2,3));
        IO.println(Math.abs(-5));
        IO.println(Math.round(3.588));
        IO.println(Math.ceil(5.66));
        IO.println(Math.floor(7.6));
        IO.println(Math.max(10,8));
        double a = 3;
        double b = 5;
        double resulat;
        resulat = Math.pow(a, 2)+Math.pow(b,2);
        IO.println(Math.sqrt(resulat));

    }
}