class Solution {
    public String gcdOfStrings(String str1, String str2) {
        String s1=str1.concat(str2);
        String s2=str2.concat(str1);
        if(!s1.equals(s2)) return "";
        int gcd=findgcd(str1.length(),str2.length());
        return s1.substring(0,gcd);
    }
    int findgcd(int a, int b){
        if(b==0) return a;
        return findgcd(b,a%b);
    }
}