class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st = new Stack<>();
        int n = tokens.length;
        for(String c:tokens){
            if(c.equals("+")){
                st.push(st.pop()+st.pop());
            }else if(c.equals("-")){
                int a = st.pop();
                int b = st.pop();
                st.push(b-a);
            }else if(c.equals("*")){
                st.push(st.pop()*st.pop());
            }else if(c.equals("/")){
                int a = st.pop();
                int b = st.pop();
                st.push(b/a);
            }else{
                st.push(Integer.parseInt(c));
            }
        }
        return st.pop();
    }
}
