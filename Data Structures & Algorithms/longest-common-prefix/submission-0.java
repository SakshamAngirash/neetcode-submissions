class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0]; 
        for(int i=0; i<strs.length; i++)
        {
            String str = strs[i]; 
            int j=0; 
            // compare characters one by one 
            while(j<prefix.length() && j<str.length() && str.charAt(j)==prefix.charAt(j)) j++; 
            prefix = prefix.substring(0,j); 
            if(prefix.isEmpty()) break; 
            
        }
        return prefix; 
        
    }
}