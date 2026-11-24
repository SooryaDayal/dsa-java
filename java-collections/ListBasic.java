import java.util.ArrayList;
import java.util.LinkedList;

public class ListBasic {
    public static void main(String[] args){

        ArrayList<Integer> arrayList= new ArrayList<>();

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(43);
        
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Element at index 1: " + arrayList.get(1));

        arrayList.remove(1);
        System.out.println("After removal: " + arrayList);

        LinkedList<Integer> linkedList= new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(43);

        System.out.println("LinkedList: " + linkedList);
        System.out.println("Element at index 1: " + linkedList.get(1));

        linkedList.remove(1);
        System.out.println("After removal: " + arrayList);

    }
}