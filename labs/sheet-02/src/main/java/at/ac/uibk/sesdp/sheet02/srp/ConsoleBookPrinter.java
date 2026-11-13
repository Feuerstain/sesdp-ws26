package at.ac.uibk.sesdp.sheet02.srp;

import java.io.PrintStream;

public class ConsoleBookPrinter implements BookPrinter {

    private final PrintStream out;

    public ConsoleBookPrinter(PrintStream out) {
        this.out = out;
    }

    @Override
    public void print(Book book) {
        out.println(book.getTitle());
        out.println(book.getContent());
    }
}
