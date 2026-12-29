class Solution {
    public void fuct(int n, int open, int closed,String str,List<String> ans){
        if(open==closed && open+closed==2*n){
            ans.add(str);
            return;
        }
        if(open<n){
            fuct(n, open + 1,closed,str+"(",ans);
        }
        if(closed<open){
            fuct(n,open,closed+1,str+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        fuct(n,0,0,"",ans);
        return ans;
    }
}