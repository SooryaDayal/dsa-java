import java.util.ArrayList;

public class RemoveDuplicates {
    public static void main(String[] args){
        
        ArrayList<Integer> list= new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(13);
        list.add(20);
        list.add(41);
        list.add(20);
        list.add(20);
        list.add(20);

        System.out.println("Original list: " + list);

        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(i).equals(list.get(j))){
                    list.remove(j);
                    j--;
                }
            }
        }
        
        System.out.println("After removal: " + list);

    


    }
    
}
