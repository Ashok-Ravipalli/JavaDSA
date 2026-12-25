/*
find the first non-repeating character
 */
public class FirstNonRepeatingChar {

    public static char firstNonRepeatingChar(String s){
        int[] count = new int[256];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)]++;
        }
        for (int i=0;i<s.length();i++){
            if(count[s.charAt(i)]==1){
                return s.charAt(i);
            }
        }
        return '_';
    }
    public static void main(String[]args){
        String str = "swiss";
        Character result= firstNonRepeatingChar(str);
        if(result == null){
            System.out.println("No non-repeating character");
        }else {
            System.out.println("First non-repeating character: " + result);
        }
    }
}
