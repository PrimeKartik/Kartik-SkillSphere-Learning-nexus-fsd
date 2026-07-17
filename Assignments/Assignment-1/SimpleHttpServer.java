import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleHttpServer {
    public static void main(String[] args) throws IOException {
        // Create an HttpServer instance on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Create a context (endpoint) mapping to our handler
        server.createContext("/api/hello", new MyHandler());

        // Use default executor
        server.setExecutor(null);

        // Start the server
        server.start();

        System.out.println("Server started on port 8080");
        System.out.println("Link: http://localhost:8080/api/hello");
    }

    static class MyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            // The output we want to send back
            String response = "Hello! My name is Kartik.";

            // Send the HTTP response status 200 OK
            t.sendResponseHeaders(200, response.length());

            // Write the response to the output stream
            OutputStream os = t.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}
