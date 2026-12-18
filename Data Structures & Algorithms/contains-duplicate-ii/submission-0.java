class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l=0;
        HashSet<Integer> w= new HashSet<>();
        for(int r=0;r< nums.length; r++){
            if((r-l)>k){
                w.remove(nums[l]);
                l++;
            }
            if(w.contains(nums[r])){
                return true;
            }
            w.add(nums[r]);
        }
        return false;
    }
}