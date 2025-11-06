package com.library.main;

import java.util.Scanner;
import com.library.dao.BookDAO;
import com.library.dao.BookDAOImpl;
import com.library.model.Book;
import com.library.model.Member;
import com.library.reception.Reception;
import com.library.util.HibernateUtil;

public class Main {
    private static final BookDAO bookDAO = new BookDAOImpl();
    private static final Reception reception = new Reception();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Add Member");
            System.out.println("6. List Members");
            System.out.println("7. Update Member");
            System.out.println("8. Delete Member");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addBook();
                case 2 -> listBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> addMember();
                case 6 -> reception.listMembers();
                case 7 -> updateMember();
                case 8 -> deleteMember();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        HibernateUtil.shutdown();
        sc.close();
    }

    private static void addBook() {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        bookDAO.addBook(new Book(title, author));
        System.out.println("Book added successfully.");
    }

    private static void listBooks() {
        var books = bookDAO.getAllBooks();
        if (books.isEmpty()) System.out.println("No books found.");
        else books.forEach(System.out::println);
    }

    private static void issueBook() {
        System.out.print("Enter book ID to issue: ");
        int id = sc.nextInt();
        Book book = bookDAO.getBook(id);
        if (book != null && !book.isIssued()) {
            book.setIssued(true);
            bookDAO.updateBook(book);
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available or already issued.");
        }
    }

    private static void returnBook() {
        System.out.print("Enter book ID to return: ");
        int id = sc.nextInt();
        Book book = bookDAO.getBook(id);
        if (book != null && book.isIssued()) {
            book.setIssued(false);
            bookDAO.updateBook(book);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid book ID or book not issued.");
        }
    }

    private static void addMember() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        reception.addMember(new Member(name, email));
        System.out.println("Member added successfully.");
    }

    private static void updateMember() {
        System.out.print("Enter member ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Member member = reception.getMember(id);
        if (member != null) {
            System.out.print("Enter new name: ");
            member.setName(sc.nextLine());
            System.out.print("Enter new email: ");
            member.setEmail(sc.nextLine());
            reception.updateMember(member);
            System.out.println("Member updated successfully.");
        } else {
            System.out.println("Member not found.");
        }
    }

    private static void deleteMember() {
        System.out.print("Enter member ID to delete: ");
        int id = sc.nextInt();
        reception.deleteMember(id);
        System.out.println("Member deleted successfully.");
    }
}
