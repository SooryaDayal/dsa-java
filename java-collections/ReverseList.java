import java.util.ArrayList;

public class ReverseList {
    public static void main(String[] args){

        ArrayList<Integer> list= new ArrayList<>();

        list.add(10);
        list.add(14);
        list.add(43);
        list.add(24);

        System.out.println("Original list: " + list);

        int left= 0;
        int right= list.size()-1;

        //Swapping the elements
        while (left<right) {
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }

        System.out.println("After reversing: " + list);

    }    
}
