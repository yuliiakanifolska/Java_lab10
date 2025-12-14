package task2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookModel {
    private final List<Book> books = new ArrayList<>();

    public BookModel() {
        books.add(new Book("Тіні забутих предків", "Михайло Коцюбинський", "Веселка", 2010, 320, 150));
        books.add(new Book("Кайдашева сім’я", "Іван Нечуй-Левицький", "Основи", 2015, 280, 120));
        books.add(new Book("Лісова пісня", "Леся Українка", "Ранок", 2012, 250, 100));
        books.add(new Book("Захар Беркут", "Іван Франко", "Веселка", 2018, 410, 180));
        books.add(new Book("Хіба ревуть воли", "Панас Мирний", "Ранок", 2016, 460, 200));
        books.add(new Book("Маруся", "Григорій Квітка-Основ’яненко", "Веселка", 2013, 190, 95));
        books.add(new Book("Intermezzo", "Михайло Коцюбинський", "Основи", 2017, 140, 80));
        books.add(new Book("Тигролови", "Іван Багряний", "Ранок", 2019, 320, 160));
        books.add(new Book("Місто", "Валер’ян Підмогильний", "Основи", 2020, 300, 170));
        books.add(new Book("Сонячна машина", "Володимир Винниченко", "Веселка", 2021, 350, 200));
    }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    public List<Book> findByPublisher(String publisher) {
        return books.stream()
                .filter(b -> b.getPublisher().equalsIgnoreCase(publisher))
                .toList();
    }

    public List<Book> findAfterYear(int year) {
        return books.stream()
                .filter(b -> b.getYear() > year)
                .toList();
    }

    public List<Book> getSortedByPublisher() {
        return books.stream()
                .sorted(Comparator.comparing(Book::getPublisher))
                .toList();
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> newBooks) {
        books.clear();
        books.addAll(newBooks);
    }
}
