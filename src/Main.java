import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import command.CommandParser;
import store.Store;

public class Main {
    static void handleClient(Socket client, CommandParser parser){
        try (   client;
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(client.getInputStream()));
                    PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {

                    System.out.println("client connected");

                    String line;
                    while ((line = in.readLine()) != null) {
                        if (line.equalsIgnoreCase("quit")) break;
                        out.println(parser.handle(line));
                    }   
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
    }
    public static void main(String[] args) throws IOException {
        CommandParser parser = new CommandParser(new Store());

        try (ServerSocket server = new ServerSocket(6379)) {
            System.out.println("listening on 6379");

            while(true){
                Socket client = server.accept();
                new Thread(() -> handleClient(client, parser)).start();

            }
        }
    }
}