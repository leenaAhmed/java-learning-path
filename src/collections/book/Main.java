package collections.book;
import java.util.Objects;
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("12345", "elda2a w al doa2", "ibn el queem", "religion"));
        library.addBook(new Book("67890", "the four questions", "hoda el nemr", "self development"));

        System.out.println("categories ");
        library.printCategories();
    }
}
