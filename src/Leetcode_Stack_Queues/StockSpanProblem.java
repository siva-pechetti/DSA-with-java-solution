package Leetcode_Stack_Queues;

import java.util.Arrays;
import java.util.Stack;

class Solution{
    public int[] calculateSpan(int[] prices) {
        int n= prices.length;
        int[] span=new int[n];
        Stack<Integer> indices=new Stack<>();
        for(int currentDay=0;currentDay<n;currentDay++){
            while(!indices.empty()&& prices[indices.peek()]<=prices[currentDay]){
                indices.pop();
            }
            if(indices.empty()){
                span[currentDay]=currentDay+1;
            }
            else{
                span[currentDay]=currentDay-indices.peek();
            }
            indices.push(currentDay);
        }
        return span;

    }

}
public class StockSpanProblem {
    public static void main(String[] args) {
        int[] prices={100,80,60,70,60,75,85};
        Solution obj=new Solution();
        System.out.println(Arrays.toString(obj.calculateSpan(prices)));
    }
}
