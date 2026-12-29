class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int size=nums.length;
        int[] result=new int[size];

        Stack<Integer> noAnsStack=new Stack<>();
        Stack<Integer> firstGreStack=new Stack<>();
        Stack<Integer> tempStack=new Stack<>();

        for(int idx=0;idx<size;idx++){
            int element=nums[idx];

            while(!firstGreStack.isEmpty() && element>nums[firstGreStack.peek()]){
                result[firstGreStack.pop()]=element;
            }

            while(!noAnsStack.isEmpty() && element>nums[noAnsStack.peek()]){
                tempStack.push(noAnsStack.pop());
            }

            while(!tempStack.isEmpty()){
                firstGreStack.push(tempStack.pop());
            }

            noAnsStack.push(idx);
        }

        while(!noAnsStack.isEmpty()){
            result[noAnsStack.pop()]=-1;
        }
        while(!firstGreStack.isEmpty()){
            result[firstGreStack.pop()]=-1;
        }

        return result;
    }
}