class Solution {
    public int sumOfMultiples(int n) {
        int three=3* (n/3)*((n/3)+1)/2;
        int five=5* (n/5)*((n/5)+1)/2;
        int seven=7* (n/7)*((n/7)+1)/2;

        int fifteen=15* (n/15)*((n/15)+1)/2;
        int thirtyfive=35* (n/35)*((n/35)+1)/2;
        int twentyone=21* (n/21)*((n/21)+1)/2;

        int onenotfive=105* (n/105)*((n/105)+1)/2;
        return three+five+seven-fifteen-thirtyfive-twentyone+onenotfive;
    }
}