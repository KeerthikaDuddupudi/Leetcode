class Solution {
    public int minOperations(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        ArrayList<Integer>list=new ArrayList<>(set);
        Collections.sort(list);
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        int right=0;
        for(int l=0;l<list.size();l++){
            while(right<list.size() && list.get(right)-list.get(l)<n){
                right++;
            }
            int cnt=right-l;
            min=Math.min(min,n-cnt);
        }
        
        return min;
    }
}