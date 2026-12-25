import java.util.Arrays;

public class MoveAllZeros {

    public static void moveZeroes(int[]arr){
        int insertPos = 0;
        for(int x: arr) {
            if (x != 0) {
                arr[insertPos++] = x;
            }
        }
        while (insertPos < arr.length){
                arr[insertPos++]=0;
         }
        }
    public static void main(String[]args){
        int[] arr = {10,40,0,40,50,0,60,70,0};
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
}
