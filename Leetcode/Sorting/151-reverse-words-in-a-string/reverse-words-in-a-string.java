class Solution {
    public String reverseWords(String s) {

       String trimSt = s.trim();
       String[] arrSt =trimSt.split("\\s+");

       List<String> listSt = Arrays.asList(arrSt);
       Collections.reverse(listSt);
        
       return String.join(" ",listSt);
    }
}