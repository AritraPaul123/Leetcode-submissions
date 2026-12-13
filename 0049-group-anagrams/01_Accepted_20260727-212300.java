class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map=new HashMap<>();
        for(String str: strs){
            char[] s=str.toCharArray();
            Arrays.sort(s);
            String s1=String.valueOf(s);
            if(!map.containsKey(s1)){
                map.put(s1, new ArrayList<>());
            }
            map.get(s1).add(str);
        }   
        List<List<String>> answer=new ArrayList<>();
        for(String key: map.keySet()){
            answer.add(map.get(key));
        }
        return answer;
    }
}