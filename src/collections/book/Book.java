package collections.book;
import java.util.Objects;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private String category;

    public Book(String isbn, String title, String author, String category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
    }

    public String getTitle(){
        return  title;
    }
    public  String getIsbn(){
        return  isbn;
    }
    public String getAuthor(){
        return  author;
    }
    public String getCategory(){
        return  category;
    }

    @Override
    public String toString(){
        return  title + " by " + author + " " + category;
    }


    @Override
    public boolean equals(Object obj){
        if( this == obj) return true ;
        if (!(obj instanceof Book)) return false; //
        Book other = (Book) obj; // casting
        return Objects.equals(this.isbn, other.isbn);
    }
    //
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

}
