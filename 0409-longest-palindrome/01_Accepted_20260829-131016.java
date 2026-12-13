class Solution {
    public int longestPalindrome(String s) {
        Map<Character, Integer> map=new HashMap<>();
        int count=0, ans=0;
        boolean oddFound=false;
       for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i), 0)+1);
       }
        for(char s1: map.keySet()){
            count=map.get(s1);
            if(count%2==0){
                ans+=count;
            }else{
                ans+=count-1;
                oddFound=true;
            }
        }
        if(oddFound){
            ans+=1;
        }
        return ans;
}
}