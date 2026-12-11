class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false; 
        int[] characterArray = new int[26]; // since there are 26 characters 
        Arrays.fill(characterArray,0); 
        for(char c: s.toCharArray())
        {
            characterArray[c-'a']++; 
        }
        for(char c:t.toCharArray())
        {
            if(characterArray[c-'a']==0) return false; 
            characterArray[c-'a']--; 
            if(characterArray[c-'a']<0) return false; 

        }
        return true; 

    }
}
