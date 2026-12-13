class Solution {
    List<String> ans;
    Map<Character, String> map;
    public List<String> letterCombinations(String digits) {
        ans=new ArrayList<>();
        map=new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        String comb="";
        solve(0, digits, comb);
        return ans;
    }
    void solve(int i, String digits, String comb){
        if(i==digits.length()){
            String temp=comb;
            ans.add(temp);
            return;
        }
        Character ch=digits.charAt(i);
        String letters=map.get(ch);
        for(int j=0;j<letters.length();j++){
            comb+=letters.charAt(j);
            solve(i+1, digits, comb);
            comb = comb.substring(0, comb.length()-1);
        }
    }
}