class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        for(char c: s.toCharArray()){
            if(isOpen(c)){
                stack.push(c);
            }else{
            if(stack.size()>0 && isClosing(stack.peek(),c)){
                stack.pop();
            }else{
                return false;
            }}
   }  
   return (stack.size()==0); 
    }
    boolean isOpen(char c){
        return (c=='(' || c=='{' || c=='[');
    }
    boolean isClosing(char c1, char c2){
      if(c1=='(' && c2==')' || c1=='{' && c2=='}' || c1=='[' && c2==']'){
          return true;
      }
      return false;
    }
}