/*
Find the Thrid largest Element in an Array
 */
public class ThridLargest {

    public static int getThridLarget(int[]arr){

        if(arr.length<3)
            return -1;

        int first = -1, secound = -1, third =-1;
       for(int x : arr){
           if(x>first){
               third = secound;
               secound = first;
               first = x;
           } else if (x > secound && x != first){
               third=secound;
               secound=x;
           }else if (x> third && x != secound && x !=first){
               third = x;
           }
       }
        return third;
    }
    public static void main (String[]args){
        int[] arr = {20,40,80,90,35,60};
        int result = getThridLarget(arr);
        System.out.println("Third largest: " + result);
    }
}
