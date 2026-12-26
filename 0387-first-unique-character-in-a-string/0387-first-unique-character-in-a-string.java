class Solution {
    public int firstUniqChar(String s) {
        Queue<Character> q=new LinkedList<>();
        int freq[]=new int[26];

        for(int index=0;index<s.length();++index){
            char ch=s.charAt(index);
            freq[ch-'a']++;
            q.offer(ch);
        }

        while(!q.isEmpty() && freq[q.peek()-'a']>=2){     //Smartly poping
            q.poll();
        }
        
        if(!q.isEmpty()){
            for(int index=0;index<s.length();++index){
                if(s.charAt(index)==q.peek()){
                    return index;
                }
            }
        }
        return -1;
    }
}