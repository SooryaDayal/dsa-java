import java.util.Scanner;
import java.util.ArrayList;

public class SearchList {
    public static void main(String[] args){
        ArrayList<Integer> list= new ArrayList<>();
        list.add(10);
        list.add(34);
        list.add(13);
        list.add(121);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number to search: ");
        int target = sc.nextInt();

        boolean found = false;

        for(int i=0; i<list.size(); i++){
            if(target==list.get(i)){
                System.out.println("The element is found at the index " + i);
                found = true;
                break;
            }
        }

        if (!found){
            System.out.println("Element not present.");
        }

        sc.close();
    }
}