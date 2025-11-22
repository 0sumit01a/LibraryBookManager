package service.java;

import Utility.IdGenerator;
import entity.Book;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books = new ArrayList<>();

    //Add a Book
    public Book addBook (String title, String author, double price){
        Book b = new Book(IdGenerator.generateId(),title,author, price);
        books.add(b);
        return b;
    }

    //Remove Book
    public boolean removeBook(int id){
        return books.removeIf(b->b.getId()==id);
    }

    //Search Book
    public Book searchBook(int id){
        return books.stream().filter(b->b.getId()==id).findFirst().orElse(null);
    }

    //List All Book
    public List<Book> getAllBooks(){
        return books;
    }
}
