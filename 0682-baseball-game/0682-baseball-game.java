class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<operations.length;i++){
            String ch=operations[i];
            if(ch.equals("C")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else if(ch.equals("D")){
                if(!st.isEmpty()){
                    int d=st.peek();
                    st.push(d*2);
                }
            }else if(ch.equals("+")){
                int a=st.pop();
                int b=st.peek();
                
                st.push(a);
                st.push(a+b);
               
            }else{
                st.push(Integer.parseInt(ch));
            }

        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}