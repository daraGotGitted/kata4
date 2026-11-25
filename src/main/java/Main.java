import ulpgc.software.BookManager;
import ulpgc.software.BookServer;

import java.io.IOException;

public class Main {
    public static void main() throws IOException, InterruptedException {
        BookServer s = new BookServer(7070);
        s.run();
        BookManager.addBook("test", 7070);
    }
}
