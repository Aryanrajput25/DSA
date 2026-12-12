class Solution {
    public int maxVowels(String s, int k) {
        int l=0,r=0, maxcount=0, count=0;
        while(r<k){
            if(isvowel(s.charAt(r))) count++;
            r++;
        }
        maxcount=count;
        while(r<s.length()){
            if(isvowel(s.charAt(l))) count--;
            l++;
            if(isvowel(s.charAt(r))) count++;
            r++;
            maxcount=Math.max(maxcount,count);
        }
        return maxcount;
    }
    boolean isvowel(char s){
        return switch(s){
            case 'a','e','i','o','u' -> true;
            default -> false;
        };
    }
}