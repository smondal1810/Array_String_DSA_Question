package PatternPrint;

public class ArmstrongNum {
    public static void main(String[] args) {
        int num = 153;
        int t1 = num;
        int arms = 0;
        int rem;
        int leng = 0;
        while (t1 != 0){
            t1 = t1/10;
            leng +=1;
        }
        int t2 = num;
        while (t2 != 0){
            rem = t2 % 10;
            int mul = 1;
            for (int i =1;i<=leng;i++ ){
                mul *= rem;
            }
            arms += mul;
            t2 /= 10;
        }
        if(num == arms){
            System.out.println("the armstrong number is :"+arms);

        }else {
            System.out.println("the number is not armstrong number :");
        }

    }
}
