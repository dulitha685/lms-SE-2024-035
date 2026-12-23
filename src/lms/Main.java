package lms;

import lms.model.*;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("B001", "OOP Basics", "Stark Jr");
        Book b2 = new Book("B002", "OOP with Java", "Josh M. Robert");
        DVD d1 = new DVD("D001", "Coding with Me", 180);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);

        library.addMember(new Student("M001", "Nimal Rajaphaksha"));
        library.addMember(new Staff("M002", "Mr. Sunil Perera"));

        library.listItems();
        library.listMembers();

        library.printAllLateFees(3);

        library.streamIfPossible(d1);
        library.streamIfPossible(b1);
    }
}
