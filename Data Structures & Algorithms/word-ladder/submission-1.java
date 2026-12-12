class Pair {
    String s;
    int dist;

    Pair(String s, int dist) {
        this.s = s;
        this.dist = dist;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            set.add(wordList.get(i));
        }
        if(!set.contains(endWord)) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord,1));
        while(!q.isEmpty()){
            String s = q.peek().s;
            int dist = q.peek().dist;
            q.poll();
            if(s.equals(endWord)) return dist;
            
            for(int i=0;i<s.length();i++){
                char[] arr = s.toCharArray();
                for(char ch = 'a'; ch <= 'z'; ch++){
                    arr[i] = ch;
                    String ns = new String(arr);
                    if(set.contains(ns)){
                        set.remove(ns);
                        q.add(new Pair(ns,dist+1));
                    }
                }
            }
        }
        return 0;
    }
}
