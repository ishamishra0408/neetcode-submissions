class Solution {
    public void rotate(int[] nums, int k) {
        int n= nums.length;
        k%=n;

        reverse(nums, 0, n-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, n-1);
    }
    private void reverse(int[] n, int l, int r){
        while(l<r){
            int t= n[l];
            n[l]= n[r];
            n[r]= t;
            l++;
            r--;
        }
    }
}