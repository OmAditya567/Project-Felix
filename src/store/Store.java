package store;
import java.util.concurrent.ConcurrentHashMap;

public class Store {
    private ConcurrentHashMap<String, String> data = new ConcurrentHashMap<>();
     
    public void set(String key, String val){
        data.put(key,val);
        return;
    }
    public String get(String key){
        return data.get(key);
    }
    public boolean del(String val){
        if(data.remove(val)!=null){
            return true;
        }
        else    return false;
    }
}
