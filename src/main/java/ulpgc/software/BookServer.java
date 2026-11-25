package ulpgc.software;

import io.javalin.Javalin;
import com.google.gson.*;
import java.util.ArrayList;

public class BookServer {
    private int port;
    private ArrayList<Book> bookList = new ArrayList<Book>();

    public BookServer(int port) {
        this.port = port;
    }

    private void addBook(String t) {
        bookList.add(new Book(bookList.size(), t));
    }

    private Book getBook(int id) {
        return bookList.get(id);
    }

    public void run() {
        Javalin.create(config -> {
            config.routes.get("/book", ctx -> {
                String idStr = ctx.queryParam("id");
                if(idStr == null || idStr.isBlank()) ctx.status(404).result("Couldn't find book");
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                ctx.status(200).result(gson.toJson(getBook(Integer.parseInt(idStr))));
            });

            config.routes.post("/book", ctx-> {
                String title = ctx.queryParam("title");
                addBook(title);
                ctx.status(200).result("Book added");
            });
            config.routes.get("/bookCount", ctx->ctx.result(String.format("%d\n", this.bookList.size())));
        }).start(this.port);
    }
}
