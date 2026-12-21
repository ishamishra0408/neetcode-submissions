class Solution {
    public int splitArray(int[] nums, int k) {
        int l=0, r= 0, res=0;
        for(int n: nums){
            l= Math.max(l, n);
            r+=n;
        }
        res= r;
        while(l<=r){
            int m= l+(r-l)/2;
            if(canSplit(nums, k, m)){
                res=m;
                r=m-1;
            }
            else{
                l=m+1;
            }
        }
        return res;
    }

    public boolean canSplit(int[] nums, int k, int largest){
        int subArray=1, currSum=0;
        for(int n: nums){
            currSum+=n;
            if(currSum>largest){
                subArray++;
                if(subArray>k){
                    return false;
                }
                currSum=n;
            }
        }
        return true;
    }
}