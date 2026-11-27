public class A44_WildcardMatching {
    //approach -> if * appears note its pos and move on
    // when no matches further come back to pos(*)+1 and continue
    //dont forget to add another ptr for another string pointing too
    public boolean isMatch(String s, String p) {
        
        int pIndx = 0, sIndx = 0;
        int stIndx = -1, matchIndx = 0;
        
        while(sIndx < s.length()){
            if(pIndx < p.length() && (p.charAt(pIndx) == '?' || p.charAt(pIndx) == s.charAt(sIndx))){
                pIndx++;
                sIndx++;
            } else if(pIndx < p.length() && p.charAt(pIndx) == '*'){
                stIndx = pIndx;
                matchIndx = sIndx;
                pIndx++;
            } else if(stIndx != -1){
                pIndx = stIndx+1;
                matchIndx++;
                sIndx = matchIndx;
            } else{
                return false;
            }
        }

        //covering remaining * at the end
        while(pIndx < p.length() && p.charAt(pIndx) == '*'){
            pIndx++;
        }

        return pIndx == p.length();
    }
}
