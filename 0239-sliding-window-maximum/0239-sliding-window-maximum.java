class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque <Integer> q=new ArrayDeque<>();
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(!q.isEmpty() && q.peekFirst()<i-k+1){
                q.pollFirst();
            }
            while(!q.isEmpty() && nums[q.peekLast()]<nums[i]){
                q.pollLast();
            }
            q.offerLast(i);
            if(i>=k-1)
            list.add(nums[q.peekFirst()]);
           
            
        }
         int ans[]=new int[list.size()];
            for(int i=0;i<ans.length;i++){
                ans[i]=list.get(i);
            }
        return ans;
    }
}