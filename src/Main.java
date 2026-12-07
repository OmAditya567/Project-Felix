import store.Store;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Store st = new Store();
        for(int i=0;i<3;i++){
            System.out.println("\nEnter key "+i+" :");
            String key = sc.nextLine();
            System.out.println("\nEnter value "+i+" :");
            String val = sc.nextLine();
            st.set(key,val);
        }
        System.out.println("\nEnter value to delete: ");
        String val = sc.nextLine();
        System.out.println(st.del(val));
        
        System.out.println("\nEnter key to get: ");
        String key = sc.nextLine();
        System.out.println(st.get(key));
        
    }
}
