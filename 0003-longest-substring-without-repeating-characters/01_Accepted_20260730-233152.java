class Solution {
    public int lengthOfLongestSubstring(String s) {
        int f=0, sp=0;
        int n=s.length();
        char[] s1=s.toCharArray();
        Map<Character, Integer> map=new HashMap<>();
        int ans=0;
        if(n==0){
            return 0;
        }
        while(sp<n){
            addToMap(s1[sp], map);
            while(!isValid(s1[sp], map)){
                deleteFromMap(s1[f], map);
                f++;
            }
            int length=sp-f+1;
            ans=Math.max(ans, length);
            sp++;
        }
        return ans;
    }
    public void addToMap(char c, Map<Character, Integer> map){
        map.put(c, map.getOrDefault(c, 0)+1);
    }
    public void deleteFromMap(char c, Map<Character, Integer> map){
        map.put(c, map.get(c)-1);
    }
    public boolean isValid(char c, Map<Character, Integer> map){
        return !(map.get(c)>1);
    }
}