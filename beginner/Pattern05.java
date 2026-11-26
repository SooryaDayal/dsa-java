package beginner;

public class Pattern05 {
    public void pattern4(int n) {
        for (int i=1; i<=n; i++){
            for(int j=n; j>=i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args){
        Pattern05 obj = new Pattern05();
        obj.pattern4(6);
    }
}

