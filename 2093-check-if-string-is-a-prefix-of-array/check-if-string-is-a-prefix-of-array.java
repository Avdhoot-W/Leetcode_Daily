class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String cur = "";
        for(int i = 0; i < words.length; i++){
            cur+=words[i];
            if(s.equals(cur))
                return true;
            if(cur.length() >= s.length())
                return false;
        }
        return false;
    }
}