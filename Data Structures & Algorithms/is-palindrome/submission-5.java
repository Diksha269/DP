class Solution {
    public boolean isPalindrome(String s) {
        int len = s.length();
        int l=0, r=len-1;
        while(l < r){
            char lChar = s.charAt(l);
            char rChar = s.charAt(r);
            if(isValid(lChar) && isValid(rChar)){
                if(Character.toLowerCase(lChar) != Character.toLowerCase(rChar)) {
                    return false;
                }
                else  { l++; r--;}
            }
            else if (!isValid(lChar)) l++;
            else if (!isValid(rChar)) r--;
            else{
                l++; r--;
            }

        }
        return true;
       
    }
    private boolean isValid(char ch){
        return ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9';
    }
}
