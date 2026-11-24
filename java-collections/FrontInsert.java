import java.util.ArrayList;
import java.util.Scanner;

public class FrontInsert {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(13);
        list.add(15);
        list.add(22);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value to insert: ");
        int num = sc.nextInt();

        System.out.println("Array before inserting:" + list);
        list.add(0, num);
        System.out.println("Array after inserting:" + list);
         
    }
    
}
