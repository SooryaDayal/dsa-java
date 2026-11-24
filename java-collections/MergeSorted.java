import java.util.ArrayList;

public class MergeSorted {
    public static void main(String[] args){
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(3);
        list1.add(5);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(2);
        list2.add(4);
        list2.add(6);
        list2.add(8);
        list2.add(10);

        ArrayList<Integer> merged = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i<list1.size() && j<list2.size()){
            if (list1.get(i)<list2.get(j)){
                merged.add(list1.get(i));
                i++;
            } else{
                merged.add(list2.get(j));
                j++;
            }
        }
        
        // Remaining elements from list1
        while (i<list1.size()){
            merged.add(list1.get(i));
            i++;
        }

        // Remaining elements from list1
        while (j<list2.size()){
            merged.add(list2.get(i));
            j++;
        }    
        
        System.out.println(merged);

        
        
    }
    
    
}
