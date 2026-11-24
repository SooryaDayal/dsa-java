import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args){
        
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(13);
        list.add(15);
        list.add(22);

        Iterator<Integer> it = list.iterator();

        while(it.hasNext()) {
            int num = it.next();

            if(num%2==0){
                it.remove();
            }
        }

        System.out.println(list);
    }
}
