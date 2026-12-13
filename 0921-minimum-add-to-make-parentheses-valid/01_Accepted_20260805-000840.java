class Solution {
    public int minAddToMakeValid(String s) {
        int count=0, ans=0;
        for(char c: s.toCharArray()){
            if(c=='('){
                count++;
            }
            else if(c==')'){
                count--;
            }
            if(count<0){
                count++;
                ans++;
            }
        }
        if(count>0){
            ans+=count;
        }
        return ans;
    }
}