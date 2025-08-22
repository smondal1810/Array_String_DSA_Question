package PatternPrint;

public class Factorial {
    public static void main(String[] args) {
        int no = 6;
        int fact  = 1;
        for (int i = 1;i<=no;i++){
            fact *= i;
        }
        System.out.println("the factorial is :"+fact);
    }
}
