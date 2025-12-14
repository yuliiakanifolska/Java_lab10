package task2;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class BookStorage {
    private static final Logger logger = LogManager.getLogger(BookStorage.class);

    private BookStorage() {}

    public static void save(List<Book> books, Path path) throws IOException {
        if (books == null) throw new IllegalArgumentException("books == null");
        if (path == null)  throw new IllegalArgumentException("path == null");

        logger.debug("Збереження {} книг у файл {}", books.size(), path);

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
            out.writeObject(new ArrayList<>(books));
        }

        logger.info("Успішно збережено {} книг у файл {}", books.size(), path);
    }

    public static List<Book> load(Path path) throws IOException, ClassNotFoundException {
        if (path == null) throw new IllegalArgumentException("path == null");

        logger.debug("Завантаження книг з файлу {}", path);

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            Object obj = in.readObject();

            if (obj instanceof List<?> raw) {
                List<Book> result = new ArrayList<>();
                for (Object o : raw) {
                    if (o instanceof Book b) result.add(b);
                }
                logger.info("Завантажено {} книг з файлу {}", result.size(), path);
                return result;
            }

            logger.warn("Файл {} не містить List<Book>", path);
            return List.of();
        }
    }
}
