class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack=new Stack<>();
        for(String s: tokens){
            if(!isOperator(s)){
                stack.push(Integer.parseInt(s));
            }else{
                int operand2=stack.pop();
                int operand1=stack.pop();
                int res=eval(operand1, operand2, s);
                stack.push(res);
            }
        }
        return stack.pop();
    }
    private boolean isOperator(String t){
        return (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/"));
    }
    private int eval(int op1, int op2, String t){
        if(t.equals("+")){
            return op1+op2;
        }
        else if(t.equals("-")){
            return op1-op2;
        }
        else if(t.equals("*")){
            return op1*op2;
        }
        else{
            return op1/op2;
        }
    }
}