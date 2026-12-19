class Solution {
    public boolean isPrefixString(String s, String[] words) {
        for(int i=0;i<words.length;i++){

        }
        int n=s.length();
        int m=words.length;
        int i=0;int j=0;
        while(i<n && j<m){
            for(int k=0;k<words[j].length();k++){
                if(i>=n || s.charAt(i)!=words[j].charAt(k))return false;
                i++;
            }
            j++;
        }
        return i==n;

    }
}