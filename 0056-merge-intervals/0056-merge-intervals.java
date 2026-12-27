class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]>list=new ArrayList<>();
        int s=intervals[0][0];
        int e=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int st=intervals[i][0];
            int end=intervals[i][1];
            if(e>=st){
              e=Math.max(e,end);
              s=Math.min(s,st);
            }else{
                list.add(new int[]{s,e});
                s=st;
                e=end;
            }
        }
        list.add(new int[]{s,e});
        
        return list.toArray(new int[list.size()][]);
        
    }
}