class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){return false;}

        int source[]=new int[26];
        for(int index=0;index<s.length();++index){ //freq of ele in both ++ -- respectively
            source[s.charAt(index)-'a']++;
            source[t.charAt(index)-'a']--;
        }
        for(int pass=0;pass<26;++pass){   //Check if all non-0
            if(source[pass]!=0){
                return false;
            }
        }return true;
    }
}