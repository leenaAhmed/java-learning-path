package collections.book;

import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private Set<String> categories = new HashSet<>();
    private Map<String, Book> booksByIsbn = new HashMap<>();

    private Map<String, BookItem> itemsByBarcode = new HashMap<>();
    private Map<String, Member> membersById =  new HashMap<>();

    public void addBook(Book b) {
        if (booksByIsbn.containsKey(b.getIsbn())) {   // mawgood 2abl keda?
            System.out.println("book already exists: " + b.getIsbn());
            return;
        }
        books.add(b);
        categories.add(b.getCategory());
        booksByIsbn.put(b.getIsbn(), b);
    }

    public Book findByIsbn(String isbn){
        return booksByIsbn.get(isbn);
    }

    public List<Book> getBooksByAuthor(String author) {
        List<Book> result1 = new ArrayList<>();
         for (Book book : books ){
             if (book.getAuthor().equals(author)){
                 result1.add(book);
             }
         }

        return result1;
    }

    public void printCategories(){
        System.out.print( "the Categories :" );
        for (String category : categories){
            System.out.print( category  +"," );
        }
    }

    public Map<String, Integer> countPerCategory() {
         Map<String, Integer> count = new HashMap<>();
         for (Book book: books){
             count.put(book.getCategory(), count.getOrDefault(book.getCategory(), 0) + 1);
         }

         return count;
    }

    public void removeBook(String isbn) {
        Book bookToRemove = booksByIsbn.get(isbn);   // 3ala tool men 8eir loop
        if (bookToRemove == null) {
            System.out.println("book not found");
            return;
        }
        books.remove(bookToRemove);
        booksByIsbn.remove(isbn);

        // law mafeesh any other book remove from category too
        String cat = bookToRemove.getCategory();
        boolean stillUsed = false;
        for (Book b : books) {
            if (b.getCategory().equals(cat)) {
                stillUsed = true;
                break;
            }
        }
        if (!stillUsed) {
            categories.remove(cat);
        }
        System.out.println("book removed");
    }

    public void addBookItem(BookItem item){
      if (itemsByBarcode.containsKey(item.getBarcode())){
          System.out.println("item exists : " + item.getBarcode());
      }
      itemsByBarcode.put(item.getBarcode(), item);
    }

    public void addMember(Member member){
       if (membersById.containsKey(member.getMemberId())){
           System.out.println("member exists : " + member.getMemberId());
       }
       membersById.put(member.getMemberId(), member);
    }

    boolean returnBook(String barcode, String memberId){

        return  false;
    }
    boolean checkout(String barcode, String memberId){
        return false;
    }
}
