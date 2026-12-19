class Solution {
    public boolean isPalindrome(String s) {
        int len = s.length();
        if(len == 1) return true;
        String sNew = "";
        for(int i=0; i<len; i++){
            char c = s.charAt(i);
            if(c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c >= '0' && c<= '9') sNew += c;
        }
        int start = 0, last = sNew.length()-1;
        if(sNew.length() == 1)return true;
        while(start < last){
            String sStr = sNew.charAt(start)+"";
            String lStr = sNew.charAt(last)+"";
            if(sStr.equalsIgnoreCase(lStr)){
                start ++; last --;
            }
            else return false;
        }
        return true;
    }
}
