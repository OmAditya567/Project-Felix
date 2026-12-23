import store.Store;

import command.CommandParser;
public class Main {
    public static void main(String[] args){
        Store st = new Store();
        CommandParser parser = new CommandParser(st);
        String[] lines = {"set name bro", "get name", "del name", "get name", "del name", "HELLO"};
        for(String s : lines){
            System.out.println("["+s+"]  ->  "+parser.handle(s));
        }
    }
}