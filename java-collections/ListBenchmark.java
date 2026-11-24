import java.util.ArrayList;
import java.util.LinkedList;

public class ListBenchmark {
public static void main(String[] args){
        
        ArrayList<Integer> arrayList = new ArrayList<>();

        long start = System.nanoTime();

        for(int i=0; i<10000; i++){
            arrayList.add(i);}
        
        long end = System.nanoTime();

        long arrayListTime = end - start;
        System.out.println("Time taken for ArrayList: " + arrayListTime + " ns");

        LinkedList<Integer> linkedList = new LinkedList<>();

        
        long startTime = System.nanoTime();

        for(int i=0; i<10000; i++){
            linkedList.add(i);}
        
        long endTime = System.nanoTime();

        long linkedListTime = endTime - startTime;
        System.out.println("Time taken for LinkedList: " + linkedListTime + " ns");




        }
    }
