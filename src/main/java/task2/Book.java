package task2;
import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private String author;
    private String publisher;
    private int year;
    private int pages;
    private double price;

    public Book(String title, String author, String publisher, int year, int pages, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format(
                "Назва: %s | Автор: %s | Видавництво: %s | Рік: %d | Сторінок: %d | Ціна: %.2f грн.\n%s",
                title, author, publisher, year, pages, price,
                "-".repeat(80)
        );
    }
}
