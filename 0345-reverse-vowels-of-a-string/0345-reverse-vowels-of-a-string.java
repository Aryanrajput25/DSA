class Solution {
    public String reverseVowels(String s) {
        int first=0, last=s.length()-1;
        StringBuilder sb=new StringBuilder(s);
        while(first<last){ 
            if(sb.charAt(first)!='a' && sb.charAt(first)!='e' &&sb.charAt(first)!='i' &&sb.charAt(first)!='o' &&sb.charAt(first)!='u' &&sb.charAt(first)!='A' &&sb.charAt(first)!='E' &&sb.charAt(first)!='I' &&sb.charAt(first)!='O' &&sb.charAt(first)!='U') first++;
            else if(sb.charAt(last)!='a' && sb.charAt(last)!='e' && sb.charAt(last)!='i' && sb.charAt(last)!='o' && sb.charAt(last)!='u' && sb.charAt(last)!='A' && sb.charAt(last)!='E' && sb.charAt(last)!='I' && sb.charAt(last)!='O' && sb.charAt(last)!='U')  last--;
            else {
                swap(sb,first,last);
                first++;
                last--;
            }
        }
        return sb.toString();
    }
    private void swap(StringBuilder sb, int first, int last){
        char temp=sb.charAt(first);
        sb.setCharAt(first,sb.charAt(last));
        sb.setCharAt(last,temp);
    }
}