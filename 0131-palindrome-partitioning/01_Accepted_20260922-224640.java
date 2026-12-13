class Solution {
    List<List<String>> ans;
    public List<List<String>> partition(String s) {
        ans=new ArrayList<>();
        List<String> partitions=new ArrayList<>();
        solve(s, partitions);
        return ans;
    }
    boolean isPalindrome(String str){
        int left=0, right=str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    void solve(String s, List<String> partitions){
        if(s==""){
            ans.add(new ArrayList<>(partitions));
            return;
        }
        for(int j=0;j<s.length();j++){
            String part=s.substring(0, j+1);
            if(isPalindrome(part)){
                partitions.add(part);
                solve(s.substring(j+1), partitions);
                partitions.remove(partitions.size()-1);
            }
        }
    }
}