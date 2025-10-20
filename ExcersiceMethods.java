import java.util.Arrays;
import java.util.Scanner;

public class ExcersiceMethods {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        /* 1 - Write a Java method to find the smallest number among three
            numbers. */
        System.out.print("Enter First number: ");
        double num1 = input.nextDouble();
        System.out.print("Enter Second number: ");
        double num2 = input.nextDouble();
        System.out.print("Enter Third number: ");
        double num3 = input.nextDouble();
        smallest(num1,num2,num3); // insert numbers here.

        /* 2 - Write a Java method that check if the entered number is negative or
        positive or zero.  */

        System.out.println("Enter Number to check if it's Positive, negative or Zero: ");
        double num4 = input.nextDouble();
        isNPZ(num4);

        input.nextLine();
        /* 3- Write a Java method to check whether a string is a valid password.
        Password rules: -Pass > 8 Characters -Pass */
        System.out.println("\nPassword rules:\n" +
                "A password must have at least ten characters.\n" +
                "A password consists of only letters and digits.\n" +
                "A password must contain at least two digits.\n" +
                "Enter Password:  ");

        String pass = input.nextLine().toLowerCase();

        isPassValid(pass);
    }

    public static void smallest(double num1, double num2, double num3){
        // bellow code checks the smalles and return a print statement.
        if (num1 <= num2 && num1<=num3){
            System.out.println("the smallest Value is: " + num1);
        } else if (num2 <= num1 && num2<=num3){
            System.out.println("the smallest Value is: " + num2);
        } else{
            System.out.println("the smallest Value is: " + num3);
        }
    }

    public static void isNPZ(double num4){
        if (num4 == 0){
            System.out.println("Entered number is Zero");
        }else if(num4>0){
            System.out.println("Entered number is Positive");
        }else {
            System.out.println("Entered number is Negative");
        }
    }

    public static void isPassValid(String pass){
        /*note, the program did not specify for the number of letter so i did not code it. */
        /*another note, I found out about the methods isDigit() and isLetter
         after i wrote the bellow code, apologies for the long code */
        String letterAndDigits = "abcdefghijklmnopqrstuvwxyz0123456789"; // will be used to check if a char is in it
        boolean valid = true; // decides at the end if the passowrd is valid
        int dCount= 0; // will count number of digits
        if (pass.length() < 10 ) // checks if password is 10 characters and more
        {
            valid = false;
            System.out.println("Password is less than 10 Characters ");
        }else {
            for (char c : pass.toCharArray()){

                if(letterAndDigits.indexOf(c) == -1){
                    valid = false;
                    System.out.println("Password contains an invalid Character");
                    break;
                }

                if (c >= '0' && c <= '9')
                {  dCount++; }  // checks if the character is a digit by checking its Unicode, 0=48, 9=57, anything outside it is not a digit.
            }
        }

        if (dCount <2 &&valid) // checks if the password has at least 2 digits.
        {
            valid = false;
            System.out.println("Password must have at least 2 digits");
        }

        if (valid){
            System.out.println("Password is valid");
        } else {
            System.out.println("Password is Invalid");
        }


    }



}
