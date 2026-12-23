package command;
import store.Store;

public class CommandParser {
    private Store store;
    public CommandParser(Store store){
        this.store = store;
    }
    public String handle(String line){
        line = line.trim();
        if(line.isEmpty())  return "ERR empty command";
        String[] parts = line.split("\\s+");
        String command = parts[0].toUpperCase();
        if(command.equals("SET") && (parts.length!=3)){
            return("ERR: SET needs exactly two args");
        }
        else if(command.equals("GET") && parts.length!=2){
            return("ERR: GET needs exactly one args");
        }
        else if(command.equals("DEL") && parts.length!=2){
            return("ERR: DEL needs exactly one args");
        }
        else if(!command.equals("SET") && !command.equals("GET") && !command.equals("DEL")){
            return("ERR: Unknown Command");
        }
        if (command.equals("SET")) {
            store.set(parts[1], parts[2]);   // key, value
            return "OK";
        }
        if (command.equals("GET")) {
            String value = store.get(parts[1]);
            if (value == null)  return "(nil)";
            return value;
        }

        if (command.equals("DEL")) {
            boolean deleted = store.del(parts[1]);
            return deleted ? "1" : "0";
        }
        return command;
    }
}
