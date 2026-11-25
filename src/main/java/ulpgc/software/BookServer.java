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
        this.bookList.add(new Book(bookList.size(), t));
    }

    private Book getBook(int id) {
        return this.bookList.get(id);
    }

    private void modBook(int id, String title) {
        this.bookList.set(id, new Book(id, title));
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

            config.routes.put("/book", ctx-> {
                String idStr = ctx.queryParam("id");
                String title = ctx.queryParam("title");
                if(idStr == null || idStr.isBlank()) ctx.status(400).result("No id query");
                if(title == null || title.isBlank()) ctx.status(400).result("No title query");
                modBook(Integer.parseInt(idStr), title);
                ctx.status(200).result("Entry modified");
            });

            config.routes.get("/bookCount", ctx->ctx.result(String.format("%d\n", this.bookList.size())));
        }).start(this.port);
    }
}
