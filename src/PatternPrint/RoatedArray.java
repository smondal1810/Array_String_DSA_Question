package PatternPrint;


class Roated{
    public static int[] toRoatedArray(int[] arr, int k){
        int n = arr.length;
        int[] arr1 = new int[n];
        int j = 0;
        for (int i = n-k;i<n;i++){
            arr1[j++] = arr[i];
        }for (int m = 0;m<n-k;m++){
            arr1[j++] = arr[m];
        }
        return arr1;
    }
}


public class RoatedArray {
    public static void main(String[] args) {
        int[] arr = {3,4,8,9,1};

        int[] ans = Roated.toRoatedArray(arr, 2);
        System.out.println("the roated array is :");
        for (int i = 0;i< ans.length;i++){
            System.out.print(ans[i]+" ");
        }


    }
}
