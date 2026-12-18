class Solution {
    public String countAndSay(int n) {
        StringBuilder sb=new StringBuilder();
        sb.append("1");
        for(int i=2;i<=n;i++){
            StringBuilder next=new StringBuilder();
            int idx=0;
            while(idx<sb.length()){
                char ch=sb.charAt(idx);
                int cnt=0;
                while(idx<sb.length() && ch==sb.charAt(idx)){
                        cnt++;
                        idx++;
                }
                next.append(cnt);
                next.append(ch);
            }
            sb=next;
        }
        return sb.toString();
    }
}