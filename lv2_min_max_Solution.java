class Solution {
    public String solution(String s) {
        String[] strArray = s.split(" ");
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        
        for(String strNum : strArray){
            int num = Integer.parseInt(strNum);
            
            if(num < min){
                min = num;
            }
            
            if(num > max){
                max = num;
            }            
        }       
        
        return min + " " + max;
    }
}