package PatternPrint;



class TimeRoated{
//    public static int[] toRoated(int[] arr, int k){
//
//        int n = arr.length;
//        k = k%n;
//        int[] arr2 = new int[n];
//        int j = 0;
//        for(int i = n-k;i<n;i++){
//            arr2[j++] = arr[i];
//
//
//
//        }for (int m = 0;m<n-k;m++){
//            arr2[j++] = arr[m];
//
//        }
//        return arr2;
//
//    }
    public static void Swap(int[] arr, int i , int j){
        int temp;
        temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void Reverse(int[] arr, int start, int end){

        while (start<end){
            Swap(arr,arr[start], arr[end]);
            start++;
            end--;
        }
    }

    public static int[] toRoatedArrayInSameArray(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        for (int i = n-k;i<n;i++){
            Swap(arr,arr[n-k],arr[n-1]);

        }for (int j = 0;j<n-k;j++){
            Swap(arr,arr[0],arr[n-k-1]);
        }
        for (int l = 0;l<n;l++){
            Swap(arr,arr[0],arr[n-1]);
        }
        return arr;
    }
}

public class KTimeRotaed {
    public static void main(String[] args) {

        int[] arr = {3,4,8,9,2};

        int[] ans = TimeRoated.toRoatedArrayInSameArray(arr,3);
        for (int i = 0;i< ans.length;i++){
            System.out.println(ans[i]+" ");
        }





    }
}
