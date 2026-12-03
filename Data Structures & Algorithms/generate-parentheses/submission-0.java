class Solution {
    int N;
    void f(int o,int c,StringBuilder par,List<String>ans){
        if(o==c && o==N){
            ans.add(par.toString());
            return;
        }

        if(o<N){
            par.append('(');
            f(o+1,c,par,ans);
            par.deleteCharAt(par.length()-1);
        }
        if(c<o){
            par.append(')');
            f(o,c+1,par,ans);
            par.deleteCharAt(par.length()-1);
        }
    }
    
    public List<String> generateParenthesis(int n) {
        N = n;
        List<String> ans = new ArrayList<>();
        StringBuilder par = new StringBuilder();
        f(0,0,par,ans);
        return ans;
    }
}
