package PatternPrint;

public class DeleteElementFromArray {
    public static void main(String[] args) {
        int arr[]={34,20,10,60,70};
        int index = 3;
        int j = 0;
        int newarr[] = new int[arr.length-1];

        for (int i = 0;i< arr.length;i++){

            if (i == 3){
                continue;
            }

            newarr[j] = arr[i];
            j++;

        }
        for (int k: newarr){
            System.out.println(k+" ");
        }

    }
}
