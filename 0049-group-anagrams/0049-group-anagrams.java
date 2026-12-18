class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
     HashMap<String,List<String>>map=new HashMap<>();
     List<List<String>> ana=new ArrayList<>();
    for(int i=0;i<strs.length;i++){
        ArrayList<Character>list=new ArrayList<>();
        for(char ch:strs[i].toCharArray()){
            list.add(ch);
        }
        Collections.sort(list);
        String st="";
        for(char ch:list){
            st+=ch;
        }
        map.putIfAbsent(st,new ArrayList<>());
       
        map.get(st).add(strs[i]);
      
    }
    for(List<String> n :map.values()){
        ana.add(n);
    }
return ana;
        
    }
}