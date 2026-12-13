class Solution {
    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        List<int[]> ans=new ArrayList<>();
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        ans.add(intervals[0]);
        for(int i=1;i<n;i++){
            int[] last=ans.get(ans.size()-1);
            if(last[1]<intervals[i][0]){
                ans.add(intervals[i]);
            }else{
                last[1]=Math.max(last[1], intervals[i][1]);
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}