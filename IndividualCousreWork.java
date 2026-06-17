

package vu.individualcousrework;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IndividualCousreWork {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Library library = new Library();

        System.out.println("=================================");
        System.out.println(" LIBRARY MANAGEMENT SYSTEM ");
        System.out.println("=================================");

        // Enter Books
        System.out.print("Enter number of books: ");
        int numBooks = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= numBooks; i++) {

            System.out.println("\nEnter Book " + i + " Details");

            System.out.print("ISBN: ");
            String isbn = input.nextLine();

            System.out.print("Title: ");
            String title = input.nextLine();

            System.out.print("Author: ");
            String author = input.nextLine();

            Book book = new Book(isbn, title, author);
            library.addBook(book);
        }

        // Enter Members
        System.out.print("\nEnter number of members: ");
        int numMembers = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= numMembers; i++) {

            System.out.println("\nEnter Member " + i + " Details");

            System.out.print("Member ID: ");
            String memberId = input.nextLine();

            System.out.print("Member Name: ");
            String name = input.nextLine();

            Member member = new Member(memberId, name);
            library.registerMember(member);
        }

        System.out.println("\nCURRENT LIBRARY STATUS");
        System.out.println(library);

        // Borrow Book
        System.out.println("\nBORROW A BOOK");

        System.out.print("Enter ISBN: ");
        String borrowISBN = input.nextLine();

        System.out.print("Enter Member ID: ");
        String borrowMember = input.nextLine();

        if (library.lendBook(borrowISBN, borrowMember)) {
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Borrowing failed.");
        }

        System.out.println("\nLIBRARY STATUS AFTER BORROWING");
        System.out.println(library);

        // Return Book
        System.out.println("\nRETURN A BOOK");

        System.out.print("Enter ISBN: ");
        String returnISBN = input.nextLine();

        System.out.print("Enter Member ID: ");
        String returnMember = input.nextLine();

        if (library.returnBook(returnISBN, returnMember)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Return failed.");
        }

        System.out.println("\nFINAL LIBRARY STATUS");
        System.out.println(library);
    }
}

/* =========================
   BOOK CLASS
   ========================= */

class Book {

    private String isbn;
    private String title;
    private String author;
    private boolean available;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book [ISBN=" + isbn
                + ", Title=" + title
                + ", Author=" + author
                + ", Available=" + available + "]";
    }
}

/* =========================
   MEMBER CLASS
   ========================= */

class Member {

    private String memberId;
    private String name;
    private List<Loan> loans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        loans = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String toString() {
        return "Member [ID=" + memberId
                + ", Name=" + name + "]";
    }
}

/* =========================
   LOAN CLASS
   ========================= */

class Loan {

    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(Member member,
                Book book,
                LocalDate borrowDate,
                LocalDate dueDate) {

        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    @Override
    public String toString() {
        return "Loan [Member="
                + member.getName()
                + ", Book="
                + book.getTitle()
                + ", Borrow Date="
                + borrowDate
                + ", Due Date="
                + dueDate + "]";
    }
}

/* =========================
   LIBRARY CLASS
   ========================= */

class Library {

    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean lendBook(String isbn, String memberId) {

        Book foundBook = null;
        Member foundMember = null;

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                foundBook = book;
            }
        }

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                foundMember = member;
            }
        }

        if (foundBook == null || foundMember == null) {
            return false;
        }

        if (!foundBook.isAvailable()) {
            System.out.println("Book already borrowed.");
            return false;
        }

        Loan loan = new Loan(
                foundMember,
                foundBook,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        foundMember.addLoan(loan);
        foundBook.setAvailable(false);

        return true;
    }

    public boolean returnBook(String isbn, String memberId) {

        for (Member member : members) {

            if (member.getMemberId().equals(memberId)) {

                Loan foundLoan = null;

                for (Loan loan : member.getLoans()) {

                    if (loan.getBook().getIsbn().equals(isbn)) {
                        foundLoan = loan;
                        break;
                    }
                }

                if (foundLoan != null) {

                    member.removeLoan(foundLoan);
                    foundLoan.getBook().setAvailable(true);

                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public String toString() {

        String output = "\n===== LIBRARY STATUS =====\n";

        output += "\nBOOKS:\n";

        for (Book book : books) {
            output += book + "\n";
        }

        output += "\nMEMBERS:\n";

        for (Member member : members) {
            output += member + "\n";
        }

        return output;
    }
}