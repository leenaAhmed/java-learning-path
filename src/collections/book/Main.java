package collections.book;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("12345", "elda2a w al doa2", "ibn el queem", "religion"));
        library.addBook(new Book("67890", "the four questions","hoda el nemr","self development"));
        library.addBook(new Book("85223", "elda2a w al doa2", "ibn el queem", "religion"));
        library.addBook(new Book("74123", "elda2a w al doa2", "ibn el queem", "religion"));
        library.addBook(new Book("12345", "elda2a w al doa2", "ibn el queem", "religion"));


        System.out.println("book is :"+ library.findByIsbn("12345"));

        Book book1 = new Book("57496", "little princes" , "meshfakra" , "drama");
        library.addBook(book1);
        library.addBookItem(new BookItem("v1" , book1));
        library.addBookItem(new BookItem("v2" , book1));
        library.addBookItem(new BookItem("v1" , book1));

        library.addMember(new Member("55" , "lina"));
        library.printCategories();
        library.addMember(new Member("66", "aya"));
//        System.out.println(library.checkout("v1" , "55"));
//         System.out.println(library.checkout("v1" , "66"));
//        System.out.println(library.checkout("v2" , "66"));
//
//        System.out.print(library.returnBook("v2" , "66"));

        // 66
        try {
            library.checkout("v1", "66");
            System.out.println("done");
        } catch (IllegalStateException e) {
            System.out.println("failed " + e.getMessage());
        }

        // 3) 3odw msh mawgood
        try {
            library.checkout("v2", "99");
            System.out.println("done");
        } catch (IllegalArgumentException e) {
            System.out.println("failed: " + e.getMessage());
        }
    }
}