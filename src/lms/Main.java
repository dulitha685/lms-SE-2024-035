package lms;

import lms.model.Book;
import lms.model.Member;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("OOP Basics", "Stark Jr", "001-214578"));
        library.addBook(new Book("OOP with Java", "Josh M. Robert", "001-114457"));
        library.addBook(new Book("Python For Beginners", "Marting C.", "001-225583"));

        library.addMember(new Member("M001", "Nimal Senerath"));
        library.addMember(new Member("M002", "Sunil Perera"));

        library.listBooks();
        library.listMembers();

        try {
            library.addBook(new Book("", "Nobody", "000-000000"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid book: " + e.getMessage());
        }
    }
}