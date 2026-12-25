/*
count the frequence of each character
 */
public class CountTheFrequence {

    public static void countFrequency(String str){
        int[] freq = new int[256];
        for (int i =0 ; i< str.length();i++){
            freq[str.charAt(i)]++;
        }
        for (int i =0; i<256;i++){
            if(freq[i] > 0){
                System.out.println((char) i+" : "+freq[i]+" ");
            }
        }
    }
    public static void main(String[]args){
        String str="Missing";
        countFrequency(str);
    }
}
