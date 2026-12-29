class Solution {
    public int calPoints(String[] operations) {
        int totalScore=0;
        Stack<Integer> records=new Stack<>();
        for(String str:operations){
            if(str.equals("C")){
                records.pop();
            }
            else if(str.equals("D")){
                records.push(records.peek()*2);
            }
            else if(str.equals("+")){
                int num2=records.pop();
                int num1=records.peek();
                records.push(num2);
                records.push(num1+num2);
            }
            else records.push(Integer.parseInt(str));
        }

        for(Integer i:records) totalScore+=i;
        return totalScore;
    }
}