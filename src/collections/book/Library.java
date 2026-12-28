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
            System.out.println( category  +"," );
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
          return;
      }
      itemsByBarcode.put(item.getBarcode(), item);
    }

    public void addMember(Member member){
       if (membersById.containsKey(member.getMemberId())){
           System.out.println("member exists : " + member.getMemberId());
           return;
       }
       membersById.put(member.getMemberId(), member);
    }

    boolean returnBook(String barcode, String memberId){
        BookItem item = itemsByBarcode.get(barcode);
        Member member = membersById.get(memberId);

        if(item == null || member == null){
          System.out.print("item or member not found");
          return false;
        }
        if (!(member.getBooks().contains(item))) {
            System.out.print("this member does not have this item");
            return false;
        }

        member.getBooks().remove(item);
        item.setStatus(BookStatus.AVAILABLE);
        return  true;
    }

    public void checkout(String barcode, String memberId) {
        BookItem item = itemsByBarcode.get(barcode);
        Member member = membersById.get(memberId);

        if (item == null) {
            throw new IllegalArgumentException("Item not found: " + barcode);
        }
        if (member == null) {
            throw new IllegalArgumentException("Member not found: " + memberId);
        }
        if (item.getStatus() != BookStatus.AVAILABLE) {
           //System.out.print("the book item is not available;");
            throw new IllegalStateException("the book item " + barcode + " is not available");
        }
        if (member.getTotalCheckedOutBooks() >= 5) {
            // if the memeber has 5 books ?
  //  System.out.print("the member reach the max number ; ");
   //            return false;
            throw new IllegalStateException("the member reach to the max number");
        }

        item.setStatus(BookStatus.LOANED);
        member.getBooks().add(item);
    }
}
