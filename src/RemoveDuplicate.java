import java.util.Arrays;

/*
Remove duplicates from a sorted Array
 */
public class RemoveDuplicate {

    public static int removeDuplicate(int[] arr){
        if(arr.length ==0)
            return 0;
        int i =0;
        for(int j=0;j<arr.length;j++){
            if(arr[j] != arr[i]){
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args){

        int[] arr = {10,30,70,40,50,90,25,40,50};
        Arrays.sort(arr);
        int result = removeDuplicate(arr);
        System.out.println("Number of unique elements: " + result);
        System.out.println("Array without duplicates: "
                + Arrays.toString(Arrays.copyOf(arr, result)));
    }
}
