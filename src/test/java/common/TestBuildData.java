package common;

import com.shen.pojo.AddBook;

public class TestBuildData {
    public String isbnName ="isbn"+ System.currentTimeMillis();
     public AddBook addBook(String name, String author){
         AddBook book = new AddBook();
         book.setAisle("1234");
         book.setAuthor(author);
         book.setIsbn(isbnName);
         book.setName(name);
         return book;
     }

}
