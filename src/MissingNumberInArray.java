import java.util.Arrays;

public class MissingNumberInArray {

    public static int findMissingNumber(int[]arr){
        int n = arr.length;
        int exptsum = n * (n+1)/2;
        int actSum=0;
        for(int x :arr){
            actSum+=x;
        }
        return exptsum-actSum;
    }
    public static void main(String[]args){

        int[] arr = {1,3,0};

        System.out.println("Missing number: " + findMissingNumber(arr));
    }
}
