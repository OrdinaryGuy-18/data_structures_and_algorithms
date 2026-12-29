class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> stack=new Stack<>();
        boolean firstVisit=true;
        int score=0;
        int tempScore=0;

        for(Character ch:s.toCharArray()){
            if(ch=='('){
                if(stack.isEmpty()){
                    firstVisit=true;
                    score+=tempScore;
                }
                if(firstVisit==false){
                    firstVisit=true;
                    stack.push(tempScore);
                }
                stack.push(0);
            }
            else{
                while(!stack.isEmpty() && stack.peek()!=0) tempScore+=stack.pop();
                if(firstVisit==true){
                    tempScore=1;
                    firstVisit=false;
                }
                else tempScore+=tempScore;
                if(!stack.isEmpty()) stack.pop();
            }
        }
        return score+tempScore;
    }
}