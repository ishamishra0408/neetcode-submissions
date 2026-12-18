public class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> h = new HashMap<>();
        int res=0, l=0, maxf=0;
        for(int r=0;r<s.length();r++){
            h.put(s.charAt(r), h.getOrDefault(s.charAt(r),0)+1);
            maxf= Math.max(maxf, h.get(s.charAt(r)));
            while((r-l+1)-maxf>k){
                h.put(s.charAt(l), h.get(s.charAt(l))-1);
                l++;
            }
            res= Math.max(res, r-l+1);
        }
        return res;
    }
}