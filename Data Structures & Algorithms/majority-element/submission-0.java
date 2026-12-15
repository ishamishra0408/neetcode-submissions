class Solution {
    public int majorityElement(int[] nums) {
        int res=0, c=0;
        for(int n: nums){
            if(c==0){
                res = n;
            }
            c+=(res==n)?1:-1;
        }
        return res;
    }
}