class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set=new TreeSet<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                set.add(ch-'0');
            }
        }
        return (set.size()>1)?set.lower(set.last()):-1;
        
    }
}