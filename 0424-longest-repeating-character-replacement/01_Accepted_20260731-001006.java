class Solution {
    public int characterReplacement(String s, int k) {
        int ans=0;
        int fp=0, sp=0;
        char[] s1=s.toCharArray();
        int maxCount=0;
        Map<Character, Integer> map=new HashMap<>();
        while(sp<s.length()){
            map.put(s1[sp], map.getOrDefault(s1[sp], 0)+1);
            maxCount=Math.max(map.get(s1[sp]),maxCount);
            int length=sp-fp+1;
            if((length-maxCount)<=k){
                ans=Math.max(ans, length);
            }else{

                map.put(s1[fp], map.get(s1[fp])-1);
                fp++;
            }
            sp++;
        }
        return ans;
    }
}