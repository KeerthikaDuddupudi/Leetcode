class Solution {
    public String reverseWords(String s) {
        String[] reversed=s.trim().split("\\s+");
        StringBuilder sc=new StringBuilder();
        for(int i=reversed.length-1;i>=0;i--){
            sc.append(reversed[i]);
            if(i!=0){
                sc.append(" ");
            }
        }
        return sc.toString();
    }
}