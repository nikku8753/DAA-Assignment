class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int sl=-1;
       char[] ch=s.toCharArray();
       for(char c:ch){
        if(Character.isDigit(c)){
            int a=c-'0';
            if(a>largest){
                sl=largest;
                largest=a;
            }
            else if(a<largest && a>sl){
                sl=a;
            }
        }

       }
       return sl; 
    }
}