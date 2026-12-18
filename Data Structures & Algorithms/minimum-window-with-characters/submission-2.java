class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()){
            return "";
        }
        Map<Character, Integer> countT = new HashMap<>();
        Map<Character, Integer> window= new HashMap<>();
        for (char c : t.toCharArray()) {
            countT.put(c, countT.getOrDefault(c, 0) + 1);
        }
        int l=0, resLen=Integer.MAX_VALUE;
        int res[]= {-1,-1};
        int have =0, need=countT.size();
        for(int r=0;r<s.length();r++){
            char ch= s.charAt(r);
            window.put(ch, window.getOrDefault(ch,0)+1);
            if(countT.containsKey(ch) && countT.get(ch).equals(window.get(ch))){
                have++;
            }
            while(have==need){
                if(r-l+1<resLen){
                    resLen=Math.min(resLen,r-l+1);
                    res[0]=l;
                    res[1]=r;
                }
                char leftChar= s.charAt(l);
                window.put(leftChar, window.get(leftChar) - 1);
                if(countT.containsKey(leftChar) && window.get(leftChar)< countT.get(leftChar)){
                    have--;
                }
                l++;
            }
        }
        return resLen==Integer.MAX_VALUE? "":s.substring(res[0], res[1]+1);
    }
}
