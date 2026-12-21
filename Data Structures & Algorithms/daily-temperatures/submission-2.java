class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        Stack<Integer> st = new Stack<>();
        int [] ans = new int[n];
        int i=n-1;
        while(i >= 0){
           while(!st.isEmpty() && temp[st.peek()] <= temp[i]) st.pop();
           if(!st.isEmpty()) ans[i] = st.peek() - i;
           st.push(i);
           i--;
         
        }
        return ans;
    }
}


/*



decreasing monotnic Stack





36
40



*/
