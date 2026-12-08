import ulpgc.software.BookManager;
import ulpgc.software.BookServer;

import java.io.IOException;

public class Main {
    public static void main() throws IOException, InterruptedException {
        BookServer s = new BookServer(7070);
        s.run();
        BookManager.postBook("Asesinato en el Orient Express", "Agatha Christie", 7070);
        BookManager.getBook(0, 7070);
        BookManager.putBook("La vida desnuda", "Mónica Carrillo", 0, 7070);
        BookManager.getBook(0, 7070);
    }
}