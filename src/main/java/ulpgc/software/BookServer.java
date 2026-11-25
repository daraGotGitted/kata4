package ulpgc.software;

import io.javalin.Javalin;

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

    public void run() {
        Javalin.create(config -> {
            config.routes.post("/book", ctx-> {
                String title = ctx.queryParam("title");
                addBook(title);
                ctx.status(200).result("Book added");
            });
            config.routes.get("/bookCount", ctx->ctx.result(String.format("%d\n", this.bookList.size())));
        }).start(this.port);
    }
}
