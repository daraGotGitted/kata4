import ulpgc.software.BookManager;
import ulpgc.software.BookServer;

import java.io.IOException;

public class Main {
    public static void main() throws IOException, InterruptedException {
        BookServer s = new BookServer();
        s.run();
        BookManager.postBook("Asesinato en el Orient Express", "Agatha Christie");
        BookManager.getBook(0);
        BookManager.putBook("La vida desnuda", "Monica Carrillo", 0);
        BookManager.getBook(0);
    }
}