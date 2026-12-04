class Solution {
    public String reverseWords(String s) {
        
       
        char[] chars =s.toCharArray();
        int i=0,
            j=0,
            n=chars.length;
      while(i<n){
        j=i;
        while(j<n&& chars[j]!=' '){
            j++;
        }
        reverse(chars,i,j-1);
        i=j+1;
      }
        return new String(chars);
    }

    public void reverse(char[] ch , int i , int j){
        while(i<j){
         char temp = ch[i];
         ch[i]=ch[j];
         ch[j]=temp;
         i++;
         j--;
        }
    }
}