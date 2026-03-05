package com;

import java.util.List;
import java.util.Scanner;

import dao.BookDao;
import dao.BookDaoImpl;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDao dao = new BookDaoImpl();

        while(true) {

            System.out.println("\n1 Add Book");
            System.out.println("2 View All Books");
            System.out.println("3 Update Book Price");
            System.out.println("4 Delete Book");
            System.out.println("5 Display Book by Title");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:
            	sc.nextLine();
                System.out.println("Enter title");
                String title = sc.nextLine();
                
                System.out.println("Enter author");
                String author = sc.nextLine();

                System.out.println("Enter price");
                double price = sc.nextDouble();

                dao.addBook(new Book(title,author,price));
                break;

            case 2:

                List<Book> books = dao.viewAllBooks();
                books.forEach(System.out::println);
                break;

            case 3:

                System.out.println("Enter book id");
                int id = sc.nextInt();


                System.out.println("Enter new price");
                double p = sc.nextDouble();

                dao.updateBookPrice(id,p);
                break;

            case 4:

                System.out.println("Enter book id");
                int d = sc.nextInt();

                dao.deleteBook(d);
                break;

            case 5:

                System.out.println("Enter title");
                sc.nextLine();
                String t = sc.nextLine();

                Book book = dao.getBookByTitle(t);

                if(book != null)
                    System.out.println(book);
                else
                    System.out.println("Book not found");
                break;

            case 6:
                System.exit(0);
            }
        }
    }
}