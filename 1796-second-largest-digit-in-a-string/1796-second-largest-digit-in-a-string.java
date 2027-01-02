class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max2 = -1;
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(!Character.isDigit(c)){
                continue;
            }
             max = Math.max(max,Character.getNumericValue(c));   
        }
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(!Character.isDigit(c)){
                continue;
            }
            int a =Character.getNumericValue(c);
            if(a ==max){
                continue;
            }
             max2 = Math.max(max2,Character.getNumericValue(c));  
        }     
         return max2;

    }
}