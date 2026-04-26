package tools;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Inputter {

    private static Scanner sc = new Scanner(System.in);

    //Enter an Integer in min max range
    public static int getAnInteger(String msg, int min, int max) {
        if (min > max) {
            int t = min;
            min = max;
            max = t;
        }
        int data = 0;
        boolean isValid;
        do {
            isValid = true;
            try {
                System.out.print(msg);
                data = Integer.parseInt(sc.nextLine().trim());
                if (data < min || data > max) {
                    isValid = false;
                    System.out.println("Please input between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                isValid = false;
                System.out.println("Please input an integer number!");
            }
        } while (!isValid);
        return data;
    }

    //Enter positive double
    public static double getADouble(String msg, double min) {
        double data = 0;
        boolean isValid;
        do {
            isValid = true;
            try {
                System.out.print(msg);
                data = Double.parseDouble(sc.nextLine().trim());
                if (data < min) {
                    isValid = false;
                    System.out.println("Please input a number >= " + min);
                }
            } catch (NumberFormatException e) {
                isValid = false;
                System.out.println("Please input a valid number!");
            }
        } while (!isValid);
        return data;
    }

    //Enter not empty string
    public static String getString(String msg) {
        String data = "";
        do {
            System.out.print(msg);
            data = sc.nextLine().trim();
            if (data.isEmpty()) {
                System.out.println("Input cannot be empty!");
            }
        } while (data.isEmpty());
        return data;
    }

    //Enter string with pattern
    public static String getString(String msg, String pattern) {
        String data = "";
        boolean isValid;
        do {
            isValid = true;
            System.out.print(msg);
            data = sc.nextLine().trim();
            if (!Acceptable.isValid(data, pattern)) {
                isValid = false;
                System.out.println("Invalid format! Please try again.");
            }
        } while (!isValid);
        return data;
    }

    //Enter date format dd/MM/yyyy
    public static Date getDate(String msg) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        Date date = null;
        boolean isValid;
        do {
            isValid = true;
            System.out.print(msg);
            String input = sc.nextLine().trim();
            try {
                date = sdf.parse(input);
            } catch (ParseException e) {
                isValid = false;
                System.out.println("Invalid date format! Please use dd/MM/yyyy");
            }
        } while (!isValid);
        return date;
    }

    //Enter Yes No
    public static boolean getYesNo(String msg) {
        String input = "";
        do {
            System.out.print(msg);
            input = sc.nextLine().trim().toUpperCase();
            if (!input.equals("Y") && !input.equals("N")) {
                System.out.println("Please input Y or N!");
            }
        } while (!input.equals("Y") && !input.equals("N"));

        if (input.equals("Y")) {
            return true;
        } else {
            return false;
        }
    }
}
