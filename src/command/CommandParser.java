package command;

import store.Store;

public class CommandParser {
    private final Store store;

    public CommandParser(Store store) {
        this.store = store;
    }

    public String handle(String line) {
        if (line == null) return "ERR: empty command";
        line = line.trim();
        if (line.isEmpty()) return "ERR: empty command";

        String[] parts = line.split("\\s+");
        String command = parts[0].toUpperCase();

        switch (command) {
            case "SET":
                if (parts.length != 3) return "ERR: SET needs exactly two args";
                store.set(parts[1], parts[2]);
                return "OK";

            case "GET":
                if (parts.length != 2) return "ERR: GET needs exactly one arg";
                String value = store.get(parts[1]);
                return value == null ? "Not Found" : value;

            case "DEL":
                if (parts.length != 2) return "ERR: DEL needs exactly one arg";
                return store.del(parts[1]) ? "Deleted Successfully" : "Key does not exist";

            case "EXPIRE":
                if (parts.length != 3) return "ERR: EXPIRE needs exactly two args";
                long seconds;
                try {
                    seconds = Long.parseLong(parts[2]);
                } catch (NumberFormatException e) {
                    return "ERR: seconds must be a valid integer";
                }
                return store.expire(parts[1], seconds)
                        ? "OK"
                        : "ERR: MAP does not contain " + parts[1];

            case "TTL":
                if (parts.length != 2) return "ERR: TTL needs exactly one arg";
                long ttl = store.ttl(parts[1]);
                if (ttl == -2) return "ERR: MAP does not contain " + parts[1];
                if (ttl == -1) return "There is no deadline for " + parts[1];
                return "Deadline (in seconds): " + ttl;

            default:
                return "ERR: Unknown Command";
        }
    }
}