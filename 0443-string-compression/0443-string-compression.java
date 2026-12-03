class Solution {
    public int compress(char[] chars) {
        StringBuilder sb=new StringBuilder();
        if(chars.length==1) return 1;
        sb.append(chars[0]);
        int count=1;
        for(int i=1;i<chars.length;i++){
            if(chars[i]==chars[i-1]) count++;
            else{
                if(count!=1)sb.append(count);
                sb.append(chars[i]);
                count=1;
            }
        }
        if(count!=1)sb.append(count);
        String ans=sb.toString();
        for(int i=0;i<ans.length();i++){
            chars[i]=ans.charAt(i);
        }
        return ans.length();
    }
}