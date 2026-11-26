public class Pattern03 {

    public void pattern3(int n){
        for(int i=0; i<n; i++){
            for(int j=1; j<=i+1; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Pattern03 obj = new Pattern03();
        obj.pattern3(4);
    }

    }

    
    

