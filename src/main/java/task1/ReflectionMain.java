package task1;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ReflectionMain {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Завдання 1 (Reflection)");
        System.out.println("1) Створити рядок як літерал");
        System.out.println("2) Ввести рядок з клавіатури");
        System.out.print("Оберіть варіант (1/2): ");

        int mode = readInt(sc);

        String s;
        if (mode == 1) {
            s = "Hi";
        } else {
            System.out.print("Введіть рядок: ");
            s = sc.nextLine();
        }

        System.out.println("\nРядок до зміни");
        System.out.println(s);

        System.out.println("\nЯк задати нове значення?");
        System.out.println("1) Програмно (Bye)");
        System.out.println("2) Ввести з клавіатури");
        System.out.print("Оберіть (1/2): ");

        int replaceMode = readInt(sc);

        String newValue;
        if (replaceMode == 1) {
            newValue = "Bye";
        } else {
            System.out.print("Введіть нове значення: ");
            newValue = sc.nextLine();
        }

        changeStringValueViaReflection(s, newValue);

        System.out.println("\nРядок після зміни");
        System.out.println(s);
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Введіть число 1 або 2: ");
            }
        }
    }


    private static void changeStringValueViaReflection(String target, String newValue) throws Exception {
        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);

        byte[] bytesUtf16 = newValue.getBytes(java.nio.charset.StandardCharsets.UTF_16LE);
        valueField.set(target, bytesUtf16);

        Field coderField = String.class.getDeclaredField("coder");
        coderField.setAccessible(true);
        coderField.setByte(target, (byte) 1);
    }


    private static void setCoder(String target, byte coderValue) throws Exception {
        Field coderField = String.class.getDeclaredField("coder");
        coderField.setAccessible(true);
        coderField.setByte(target, coderValue);
    }
}
