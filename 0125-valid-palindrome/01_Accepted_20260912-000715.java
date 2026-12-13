class Solution {
    public boolean isPalindrome(String s) {
        int left=0, right=s.length()-1;
        while(left<right){
            if(!Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }else if(!Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }else{
                char s1=Character.toLowerCase(s.charAt(left));
                char s2=Character.toLowerCase(s.charAt(right));
                if(s1!=s2){
                    return false;
                }else{
                    left++;
                    right--;
                }
            }
        }
        return true;
    }
}