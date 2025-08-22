package PatternPrint;

class Swap{
    public static void toSwap(int[] arr, int i, int j){
        int temp;
        temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    public static int[] toReverse(int[] arr){
        int i = 0; int j = arr.length - 1;
        while (i<j){
            toSwap(arr, i, j);
            i++;
            j--;
        }
        return arr;
    }
}

public class ArrayReverse {
    public static void main(String[] args) {

        int[] arr = {3,4,5,7,3};

        Swap.toReverse(arr);

        for (int i = 0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }



//        int[] arr = {2,3,4,5,6};
//        int[] arr2 = new int[arr.length];
//        int j = 0;
//        for (int i = 4;i>=0;i--){
//            arr2[j++]=arr[i];
//        }
//        for (int k: arr2){
//            System.out.println(k);
//        }

    }
}
