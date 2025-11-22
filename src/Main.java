import entity.Book;
import service.java.LibraryService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LibraryService ls = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n1. Add Book\n2. Remove Book\n3. Search Book\n4. View All\n5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch(ch){
                case 1:
                    sc.nextLine();
                    System.out.println("Title : ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    Book b = ls.addBook(title, author, price);
                    System.out.println("Book Added: " + b);
                    break;
                case 2:
                    System.out.println("Enter the book id to remove");
                    int id = sc.nextInt();
                    System.out.println(ls.removeBook(id)?"Removed":"Not Found");
                    break;
                case 3:
                    System.out.println("Enter Book id to search : ");
                    int sId = sc.nextInt();
                    Book sb = ls.searchBook(sId);
                    System.out.println(sb!=null?sb:"NotFOund");
                    break;
                case 4:
                    ls.getAllBooks().forEach(System.out::println);
                    break;
                case 5:
                    return;
            }
        }
    }
}