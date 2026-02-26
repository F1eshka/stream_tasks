package stream_tasks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class BookNotAvailableException extends Exception {
    public BookNotAvailableException(String message) {
        super(message);
    }
}

class Book {
    private String title;
    private String author;
    private int year;
    private boolean available;

    public Book(String title, String author, int year, boolean available) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return title + " - " + author + " (" + year + ")";
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void borrowBook(String title) throws BookNotAvailableException {
        Book bookToBorrow = books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElseThrow(() -> new BookNotAvailableException("Книгу з назвою '" + title + "' не знайдено."));

        if (!bookToBorrow.isAvailable()) {
            throw new BookNotAvailableException("Книга '" + title + "' вже позичена іншим читачем.");
        }

        bookToBorrow.setAvailable(false);
        System.out.println("Успішно позичено: " + title);
    }

    public List<Book> getAvailableBooks() {
        return books.stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Book> getBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public void getStatistics() {
        long availableCount = books.stream()
                .filter(Book::isAvailable)
                .count();

        Book oldestBook = books.stream()
                .min(Comparator.comparingInt(Book::getYear))
                .orElse(null);

        boolean hasNewBooks = books.stream()
                .anyMatch(b -> b.getYear() > 2000);

        System.out.println("Кількість доступних книг: " + availableCount);
        System.out.println("Найстаріша книга: " + (oldestBook != null ? oldestBook.getTitle() : "немає даних"));
        System.out.println("Чи є книги новіші за 2000 рік: " + (hasNewBooks ? "Так" : "Ні"));
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("Кобзар", "Шевченко", 1840, true));
        library.addBook(new Book("Гайдамаки", "Шевченко", 1841, true));
        library.addBook(new Book("Grid Systems in Graphic Design", "Josef Müller-Brockmann", 1981, true));
        library.addBook(new Book("365 and more. A year of graphic design", "Aleksei Ivanov", 2020, true));
        library.addBook(new Book("Тіні забутих предків", "Коцюбинський", 1911, true));
        library.addBook(new Book("Захар Беркут", "Франко", 1883, true));
        library.addBook(new Book("Тигролови", "Багряний", 1944, true));
        library.addBook(new Book("Java Concurrency in Practice", "Brian Goetz", 2006, false));

        List<Book> availableSorted = library.getAvailableBooks().stream()
                .sorted(Comparator.comparingInt(Book::getYear))
                .collect(Collectors.toList());

        System.out.println("--- Доступні книги (за роком видання) ---");
        availableSorted.forEach(System.out::println);

        System.out.println("\n--- Позичення книг ---");
        try {
            library.borrowBook("Кобзар");
            library.borrowBook("Гаррі Поттер");
        } catch (BookNotAvailableException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        System.out.println("\n--- Книги автора 'Шевченко' ---");
        library.getBooksByAuthor("Шевченко").forEach(System.out::println);

        System.out.println("\n--- Статистика бібліотеки ---");
        library.getStatistics();
    }
}