class Solution {
    public boolean isAnagram(String s, String t) {
        PriorityQueue<Character> pq1=new PriorityQueue<>();
        PriorityQueue<Character> pq2=new PriorityQueue<>();
        if (s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            pq1.add(s.charAt(i));
        }
        for(int i=0;i<t.length();i++){
            pq2.add(t.charAt(i));
        }
        for(int i=0;i<t.length();i++){
            if(!pq1.poll().equals(pq2.poll())){
                return false;
            }
        }
        return true;

    }
}