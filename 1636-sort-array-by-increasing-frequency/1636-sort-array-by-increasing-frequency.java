class Solution {
    public int[] frequencySort(int[] nums) {
        int [] arr=new int[nums.length];
        int idx=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>list=new ArrayList<>(map.keySet());

        Collections.sort(list,(a,b)->{
            if(map.get(a)!=map.get(b)){
                return map.get(a)-map.get(b);
            }else{
                return b-a;
            }

        });
        
        for(int num:list){
            int freq=map.get(num);
            for(int i=0;i<freq;i++){
                arr[idx++]=num;
            }
        }
        return arr;
        
    }
}