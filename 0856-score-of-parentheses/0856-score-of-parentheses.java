class Solution {
    public int scoreOfParentheses(String s) {
        int[] stack=new int[50];
        int top=-1;
        boolean firstVisit=true;
        int score=0;
        int tempScore=0;

        for(Character ch:s.toCharArray()){
            if(ch=='('){
                if(top==-1){
                    firstVisit=true;
                    score+=tempScore;
                }
                if(firstVisit==false){
                    firstVisit=true;
                    stack[++top]=tempScore;
                }
                stack[++top]=0;
            }
            else{
                while(top!=-1 && stack[top]!=0) tempScore+=stack[top--];
                if(firstVisit==true){
                    tempScore=1;
                    firstVisit=false;
                }
                else tempScore+=tempScore;
                if(top!=-1) top--;
            }
        }
        return score+tempScore;
    }
}