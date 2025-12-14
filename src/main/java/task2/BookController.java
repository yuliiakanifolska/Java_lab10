package task2;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class BookController {
    private static final Logger logger = LogManager.getLogger(BookController.class);

    private final BookModel model;
    private final BookView view;

    public BookController(BookModel model, BookView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        logger.info("Програма запущена (BookController.start)");

        int choice;
        do {
            choice = view.getUserChoice();
            logger.info("Вибір користувача: {}", choice);

            switch (choice) {
                case 1 -> findByAuthor();
                case 2 -> findByPublisher();
                case 3 -> findAfterYear();
                case 4 -> sortByPublisher();
                case 5 -> view.printBooks(model.getBooks());
                case 6 -> saveBooks();
                case 7 -> loadBooks();
                case 8 -> view.chooseLanguage();
                case 0 -> {
                    logger.info("Вихід із програми");
                    view.printMessage("msg.exit");
                }
                default -> {
                    logger.warn("Невірний вибір пункту меню: {}", choice);
                    view.printMessage("msg.invalid");
                }
            }
        } while (choice != 0);
    }

    private void findByAuthor() {
        String author = view.getAuthorInput();
        logger.debug("Пошук книг за автором: {}", author);

        List<Book> result = model.findByAuthor(author);
        logger.info("Знайдено книг за автором '{}': {}", author, result.size());

        view.printBooks(result);
    }

    private void findByPublisher() {
        String publisher = view.getPublisherInput();
        logger.debug("Пошук книг за видавництвом: {}", publisher);

        List<Book> result = model.findByPublisher(publisher);
        logger.info("Знайдено книг за видавництвом '{}': {}", publisher, result.size());

        view.printBooks(result);
    }

    private void findAfterYear() {
        int year = view.getYearInput();
        logger.debug("Пошук книг після року: {}", year);

        List<Book> result = model.findAfterYear(year);
        logger.info("Знайдено книг після {} року: {}", year, result.size());

        view.printBooks(result);
    }

    private void sortByPublisher() {
        logger.debug("Сортування книг за видавництвом");
        List<Book> sorted = model.getSortedByPublisher();
        logger.info("Відсортовано книг: {}", sorted.size());
        view.printBooks(sorted);
    }

    private void saveBooks() {
        String pathStr = view.getFilePathInput();
        if (pathStr == null || pathStr.isBlank()) {
            logger.warn("Спроба збереження з порожнім шляхом");
            view.printMessage("msg.emptyPath");
            return;
        }

        try {
            BookStorage.save(model.getBooks(), java.nio.file.Path.of(pathStr));
            logger.info("Книги збережено у файл: {}", pathStr);
            view.printMessage(view.tr("msg.saved") + " " + pathStr);

        } catch (FileNotFoundException e) {
            logger.error("Неможливо створити/відкрити файл для запису: {}", pathStr, e);
            view.printMessage(view.tr("msg.saveError") + " " + e.getMessage());

        } catch (SecurityException e) {
            logger.error("Недостатньо прав доступу для запису у файл: {}", pathStr, e);
            view.printMessage("msg.noWriteRights");

        } catch (IOException e) {
            logger.error("Помилка збереження у файл: {}", pathStr, e);
            view.printMessage(view.tr("msg.saveError") + " " + e.getMessage());
        }
    }

    private void loadBooks() {
        String pathStr = view.getFilePathInput();
        if (pathStr == null || pathStr.isBlank()) {
            logger.warn("Спроба завантаження з порожнім шляхом");
            view.printMessage("msg.emptyPath");
            return;
        }

        try {
            List<Book> loaded = BookStorage.load(java.nio.file.Path.of(pathStr));

            if (loaded.isEmpty()) {
                logger.warn("Файл порожній або не містить коректних записів: {}", pathStr);
                view.printMessage("msg.loadEmpty");
                return;
            }

            model.setBooks(loaded);
            logger.info("Завантажено {} книги(г) з файлу {}", loaded.size(), pathStr);
            view.printMessage(view.tr("msg.loaded") + " " + loaded.size());

        } catch (FileNotFoundException e) {
            logger.error("Файл не знайдено: {}", pathStr, e);
            view.printMessage(view.tr("msg.fileNotFound") + " " + pathStr);

        } catch (SecurityException e) {
            logger.error("Недостатньо прав доступу для читання файлу: {}", pathStr, e);
            view.printMessage("msg.noReadRights");

        } catch (IOException e) {
            logger.error("Помилка читання з файлу: {}", pathStr, e);
            view.printMessage(view.tr("msg.readError") + " " + e.getMessage());

        } catch (ClassNotFoundException e) {
            logger.error("Клас task2.Book недоступний при десеріалізації: {}", pathStr, e);
            view.printMessage(view.tr("msg.classMissing") + " " + e.getMessage());
        }
    }
}
