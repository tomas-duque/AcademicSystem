package cesde.util;

import java.util.Scanner;

public class TypeValidator {

    static Scanner sc = new Scanner(System.in);

    public static int validateInt(String prompt) {

        while (true) {
            try {
                System.out.print(prompt + ": ");
                int value = sc.nextInt();
                sc.nextLine();
                return value;

            } catch (Exception e) {
                System.out.println("Ingrese un número entero válido");
                sc.nextLine();
            }
        }
    }

    public static double validateDouble(String prompt) {

        while (true) {
            try {
                System.out.print(prompt + ": ");
                double value = sc.nextDouble();
                sc.nextLine();
                return value;

            } catch (Exception e) {
                System.out.println("Ingrese un número decimal válido");
                sc.nextLine();
            }
        }
    }

    public static boolean validateBoolean(String prompt) {

        while (true) {

            System.out.print(prompt + " (true/false): ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("true")) return true;
            if (input.equals("false")) return false;

            System.out.println("Ingrese solo true o false");
        }
    }

    public static String validateString(String prompt) {

        while (true) {

            System.out.print(prompt + ": ");
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("El campo no puede estar vacío");
        }
    }
}
