package store;
import java.util.HashMap;

public class Store {
    private HashMap<String, String> data = new HashMap<>();
     
    public void set(String key, String val){
        data.put(key,val);
        return;
    }
    public String get(String key){
        return data.get(key);
    }
    public boolean del(String val){
        boolean x = data.containsKey(val);
        data.remove(val);
        return x;
    }
}
