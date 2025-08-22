package PatternPrint;

public class InsertingElementInArray {
    public static void main(String[] args) {
        int[] arr = {2,7,8,4,9};
        int index = 2;
        int element = 90;
        int[] newarr = new int[arr.length+1];
        for (int i = 0;i<index;i++){
            newarr[i]=arr[i];


        }newarr[index] = element;
        for (int j = index;j< arr.length;j++){
            newarr[j+1] = arr[j];
        }
        for (int k: newarr){
            System.out.println(k+" ");
        }
    }
}
