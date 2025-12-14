package task2;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);

    private Locale locale = new Locale("uk");
    private ResourceBundle bundle = ResourceBundle.getBundle("location.messages", locale);

    public int getUserChoice() {
        System.out.println("""
                """.trim());
        System.out.println(bundle.getString("menu.title"));
        System.out.println(bundle.getString("menu.1"));
        System.out.println(bundle.getString("menu.2"));
        System.out.println(bundle.getString("menu.3"));
        System.out.println(bundle.getString("menu.4"));
        System.out.println(bundle.getString("menu.5"));
        System.out.println(bundle.getString("menu.6"));
        System.out.println(bundle.getString("menu.7"));
        System.out.println(bundle.getString("menu.8"));
        System.out.println(bundle.getString("menu.0"));
        System.out.println();

        System.out.print(bundle.getString("prompt.choice") + " ");
        return readInt();
    }

    public void chooseLanguage() {
        System.out.println(bundle.getString("lang.choose"));
        System.out.println(bundle.getString("lang.uk"));
        System.out.println(bundle.getString("lang.en"));
        System.out.print("> ");

        int choice = readInt();
        if (choice == 2) {
            setLocale(Locale.ENGLISH);
        } else {
            setLocale(new Locale("uk"));
        }

        System.out.println(bundle.getString("lang.changed"));
    }

    public void setLocale(Locale newLocale) {
        this.locale = newLocale;
        this.bundle = ResourceBundle.getBundle("location.messages", locale);
    }

    public String getAuthorInput() {
        System.out.print(bundle.getString("prompt.author") + " ");
        return scanner.nextLine();
    }

    public String getPublisherInput() {
        System.out.print(bundle.getString("prompt.publisher") + " ");
        return scanner.nextLine();
    }

    public int getYearInput() {
        System.out.print(bundle.getString("prompt.year") + " ");
        return readInt();
    }

    public String getFilePathInput() {
        System.out.print(bundle.getString("prompt.file") + " ");
        return scanner.nextLine();
    }

    public void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println(bundle.getString("msg.notfound"));
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public void printMessage(String msgKeyOrText) {
        if (bundle.containsKey(msgKeyOrText)) {
            System.out.println(bundle.getString(msgKeyOrText));
        } else {
            System.out.println(msgKeyOrText);
        }
    }

    public String tr(String key) {
        return bundle.getString(key);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print(">> ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
