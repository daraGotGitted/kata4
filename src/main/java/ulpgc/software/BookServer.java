package ulpgc.software;

import io.javalin.Javalin;
import com.google.gson.*;
import java.util.ArrayList;

public class BookServer {
    private final int port;
    private final ArrayList<Book> bookList = new ArrayList<Book>();

    public BookServer(int port) {
        this.port = port;
    }

    private void addBook(String t, String author) {
        this.bookList.add(new Book(bookList.size(), t, author));
    }

    private Book getBook(int id) {
        return this.bookList.get(id);
    }

    private void modBook(int id, String title, String author) {
        this.bookList.set(id, new Book(id, title, author));
    }

    public void run() {
        Javalin.create(config -> {
            config.routes.get("/book", ctx -> {
                String idStr = ctx.queryParam("id");
                if(idStr == null || idStr.isBlank() || Integer.parseInt(idStr) >= this.bookList.size()) {
                    ctx.status(404).result("Couldn't find book");
                    return;
                }

                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                ctx.status(200).result(gson.toJson(getBook(Integer.parseInt(idStr))));
            });

            config.routes.get("/author/{author}", ctx -> {
                String author = ctx.pathParam("author");
                ArrayList<Book>bal = new ArrayList<>();
                for(Book b : this.bookList) {
                    if(b.author().equals(author)) {
                        bal.add(b);
                    }
                }

                if(bal.isEmpty()) {
                    ctx.status(400).result("No books found for author");
                    return;
                }

                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                ctx.status(200).result(gson.toJson(bal));
            });

            config.routes.post("/book", ctx-> {
                String title = ctx.queryParam("title");
                String author = ctx.queryParam("author");
                addBook(title, author);
                ctx.status(200).result("Book added");
            });

            config.routes.put("/book", ctx-> {
                String idStr = ctx.queryParam("id");
                String title = ctx.queryParam("title");
                String author = ctx.queryParam("author");

                if(idStr == null || idStr.isBlank()) {
                    ctx.status(400).result("No id query");
                    return;
                }

                if(author == null || author.isBlank()) {
                    ctx.status(400).result("No author query");
                    return;
                }

                if(title == null || title.isBlank()) {
                    ctx.status(400).result("No title query");
                    return;
                }

                modBook(Integer.parseInt(idStr), title, author);
                ctx.status(200).result("Entry modified");
            });

            config.routes.get("/bookCount", ctx->ctx.result(String.format("%d\n", this.bookList.size())));
        }).start(this.port);
    }
}
