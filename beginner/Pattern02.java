public class Pattern02 {

    public void pattern2(int n) {
        for (int i=0; i<n; i++){
            for (int j=0; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Pattern02 obj = new Pattern02();
        obj.pattern2(4);
    }
}