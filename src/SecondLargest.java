/*
Find the Secon Largest Element in given Array
 */
public class SecondLargest {

    public static int getSecondLargest(int[] arr){
        if(arr.length < 2)
            return -1;
        int largest = -1, second =-1;
        for (int x: arr){
           if(x > largest){
             second = largest;
             largest = x;
           } else if(x > second && x != largest){
               second =x;
           }
        }
        return second;
    }
    public static void main(String[]args){
        int[] arr = {20,40,50,30,70,50,25,80};
        Integer result = getSecondLargest(arr);
        if(result != null){
            System.out.println(" Second Largets Element Is : "+result);
        }else {
            System.out.println("No second largest element. ");
        }
    }
}
