
/**
 * Library Management System Design
 */

import java.util.*;

class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Member {
    private String memberId;
    private String name;
    private List<Book> borrowedBooks;
    private static final int MAX_BOOKS = 5;

    public Member(String id, String name) {
        this.memberId = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean canBorrow() {
        return borrowedBooks.size() < MAX_BOOKS;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public String getMemberId() {
        return memberId;
    }
}

class Library {
    private Map<String, Book> books;
    private Map<String, Member> members;

    public Library() {
        books = new HashMap<>();
        members = new HashMap<>();
    }

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public boolean borrowBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null)
            return false;
        if (!member.canBorrow() || !book.isAvailable())
            return false;

        book.setAvailable(false);
        member.borrowBook(book);
        return true;
    }

    public void returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member != null && book != null) {
            book.setAvailable(true);
            member.returnBook(book);
        }
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books and members
        library.addBook(new Book("123", "Java Programming", "Author A"));
        library.registerMember(new Member("M001", "John Doe"));

        // Borrow and return books
        boolean borrowed = library.borrowBook("M001", "123");
        System.out.println("Book borrowed: " + borrowed);

        library.returnBook("M001", "123");
        System.out.println("Book returned");
    }
}