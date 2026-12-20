class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        st.push(s.charAt(0));
        int i = 1;
        while(i < n){
            char ch = s.charAt(i);
            if(!st.isEmpty() && st.peek() == '{' && ch == '}') st.pop();
            else if(!st.isEmpty() && st.peek() == '[' && ch == ']') st.pop();
            else if(!st.isEmpty() && st.peek() ==  '(' && ch == ')') st.pop();
            else st.push(ch);
            i++;
        }
        
        return st.isEmpty();
       
    }
}

/*





*/
