package main;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class CounterApi {
    import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

    public class CounterApp {
        private static int counter = 0; // Donnée partagée (le "Service")

        public static void main(String[] args) throws IOException {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            // On définit 4 routes distinctes
            server.createContext("/counter",   (ex) -> send(ex, "{\"value\": " + counter + "}"));
            server.createContext("/convert",   (ex) -> send(ex, "{\"result\": \"" + (counter % 3 == 0 ? "Fizz" : counter) + "\"}"));
            server.createContext("/increment", (ex) -> {
                if ("POST".equals(ex.getRequestMethod())) counter++;
                send(ex, "{\"value\": " + counter + "}");
            });
            server.createContext("/reset", (ex) -> {
                if ("PUT".equals(ex.getRequestMethod())) counter = 0;
                send(ex, "{\"value\": 0}");
            });

            System.out.println("API prête sur http://localhost:8080");
            server.start();
        }

        // Méthode utilitaire pour éviter la répétition du code technique
        private static void send(HttpExchange exchange, String response) throws IOException {
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }