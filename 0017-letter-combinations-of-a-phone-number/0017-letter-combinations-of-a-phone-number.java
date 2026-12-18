class Solution {
    private static void buildCombinations(String digits,int track,
    Map<Character, String> phoneBook,StringBuilder current,List<String> combinations){
        if(current.length()==digits.length()){
            combinations.add(current.toString());
            return;
        }
        for(int index=0;index<phoneBook.get(digits.charAt(track)).length();++index){
            char letter=phoneBook.get(digits.charAt(track)).charAt(index);
            current.append(letter);
            buildCombinations(digits,track+1,phoneBook,current,combinations);
            current.deleteCharAt(current.length()-1);
        }
    }

    public List<String> letterCombinations(String digits) {
        List<String> combinations = new ArrayList<>();
        Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");
        buildCombinations(digits,0,phoneMap,new StringBuilder(),combinations);
        return combinations;
    }
}