class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n=intervals.length;
        int[][] arr=new int[n][2];
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            arr[i][0]=intervals[i][0];
            arr[i][1]=i;
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        for(int i=0;i<n;i++){
        int start=0, end=n-1, index=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid][0]>=intervals[i][1]){
                index=arr[mid][1];
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        ans[i]=index;
    }
    return ans;
    }
}