class Solution {
    public int evalRPN(String[] tokens) {
        int i=0, n = tokens.length;
        int ans = 0;
        Stack<Integer> st = new Stack<>();
        while(i < n){
            String ch = tokens[i];
            if(ch.equals("+")){
                if(!st.isEmpty()){
                    int x = st.pop();
                    int y = st.pop();
                    st.push(x+y);
                }

            }
            else if(ch.equals("-")){
                 if(!st.isEmpty()){
                    int x = st.pop();
                    int y = st.pop();
                   st.push(-x+y);
                }

            }
            else if(ch.equals("*")){
                if(!st.isEmpty()){
                    int x = st.pop();
                    int y = st.pop();
                   st.push(x*y);
                }

            }
            else if(ch.equals("/")){
                if(!st.isEmpty()){
                    int x = st.pop();
                    int y = st.pop();
                   st.push(y/x);
                }
            }
            else {
                st.push(Integer.parseInt(ch));
            }
            i++;
        }
        return st.peek();
    }
}

/*



1 2 + 3 4 + *


3 
7

1 2 
+2 + 1


3 *

ans * 3

9




*/