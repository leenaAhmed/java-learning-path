package collections.book;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String  name ;
    private List<BookItem> books =  new ArrayList<>();


    public  Member(String memberId, String name){
        this.name = name;
        this.memberId = memberId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<BookItem> getBooks() {
        return books;
    }

    public int getTotalCheckedOutBooks(){
        return books.size();
    }
}
