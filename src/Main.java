import store.Store;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import command.CommandParser;
public class Main {
    public static void main(String[] args) throws IOException{
        Store st = new Store();
        CommandParser parser = new CommandParser(st);
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        while(true){
            String s = in.readLine();
            if(s.equalsIgnoreCase("quit") || s.equals(null)){
                break;
            }
            System.out.println("["+s+"]  ->  "+parser.handle(s));
        }
    }
}