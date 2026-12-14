class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>(); 
        for(String str:strs)
        {
            int[] charArray= new int[26]; // character array to keep count
            for(char ch: str.toCharArray())
            {
                charArray[ch-'a']++; // populating the character array 
            }
            String key = (Arrays.toString(charArray)); 
            if(map.containsKey(key))map.get(key).add(str); // add the string 
            else{
                List<String> list = new ArrayList<>(); 
                list.add(str); 
                map.put(key,list);
            }
        }
        return new ArrayList<>(map.values()); 
        
        
    }
}
