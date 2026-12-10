class Solution {  //Pattern: HasMap (+ array freq + stringBuilder)
    public List<List<String>> groupAnagrams(String[] strs) {
        Map< String,List<String> > anagramGroups=new HashMap<>(); //hashFreqcode,string

        for(String str: strs){
            //generating freqHashCode
            int freq[]=new int[26];
            for(int index=0;index<str.length();++index){
                freq[str.charAt(index)-'a']++;
            }
            StringBuilder hash_freq_code=new StringBuilder();
            for(int count: freq){
                hash_freq_code.append('@').append(count);
            }

            //Store in HashMap
            anagramGroups.computeIfAbsent(hash_freq_code.toString(),
                                            unused->new ArrayList<>() ).add(str);
        }
        return new ArrayList<>(anagramGroups.values());
    }
}