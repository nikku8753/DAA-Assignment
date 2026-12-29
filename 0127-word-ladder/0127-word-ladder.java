/*class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        /*Queue<String> q=new LinkedList<>();
        q.add(beginWord);
        HashMap<String,Boolean> vis=new HashMap<>();
        vis.put(beginWord,true);
        while(!q.isEmpty()){
            int sz=
        }
        Boolean[] vis=new Boolean[wordList.size()];

        if(!wordList.contains(endWord))return 0;
        int level=1;
        Queue<String> q=new LinkedList<>();
        q.offer(beginWord);
        int j=0;
        while(!q.isEmpty()){
            //  String curr=q.poll();
            int sz=q.size();

            for(String word:wordList){

                int count=0;
                if(curr.length()==word.length()){
                    for(int i=0;i<word.length();i++){
                        if(word.charAt(i)!=curr.charAt(i))count++;
                    }
                    if(count==1){
                         q.offer(word);
                         level++;
                        // j++;
                        //  break;
                         wordList.remove(word);
                         break;
                         }

                }
            }
        }                                                                          return level;                 
    }
}

*/
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) return 0;

        int n = wordList.size();
        boolean[] vis = new boolean[n];
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        int level = 1;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int k = 0; k < sz; k++) {
                String curr = q.poll();
                if (curr.equals(endWord)) return level;

                for (int idx = 0; idx < n; idx++) {
                    if (vis[idx]) continue;
                    String word = wordList.get(idx);

                    if (curr.length() == word.length()) {
                        int count = 0;
                        for (int i = 0; i < word.length(); i++) {
                            if (word.charAt(i) != curr.charAt(i)) count++;
                        }
                        if (count == 1) {
                            vis[idx] = true;
                            q.offer(word);
                        }
                    }
                }
            }
            level++;
        }
        return 0;
    }
}

