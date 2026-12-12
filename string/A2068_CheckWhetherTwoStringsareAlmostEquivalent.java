package string;

public class A2068_CheckWhetherTwoStringsareAlmostEquivalent {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int[] w1 = new int[26];

        for(int i=0;i<word1.length();i++){
            w1[word1.charAt(i)-'a']++;
            w1[word2.charAt(i)-'a']--;
        }

        for(int i:w1){
            if(Math.abs(i) > 3) return false;
        }
        
        return true;
    }
}
