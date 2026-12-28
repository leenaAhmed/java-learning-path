package collections.book;

public class BookItem {
    private  String barcode ;
    private  BookStatus status ;
    private  Book book ;


    public BookItem(String barcode, Book book ){
         this.barcode = barcode;
         this.status = BookStatus.AVAILABLE;
         this.book = book;
    }

    public String getBarcode(){return barcode;}

    public  BookStatus getStatus(){return status;}

    public  Book getBook(){return book;}

    public  void setBook(BookStatus status){ this.status = status; }
}
