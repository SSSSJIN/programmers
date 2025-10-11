class Solution {
    public String solution(String s) {
        String[] strArray = s.split(" "); 
        
        int min = Integer.MAX_VALUE; 
        int max = Integer.MIN_VALUE; 
        
        for(int i = 0; i < strArray.length; i++){
            int num = Integer.parseInt(strArray[i]);
            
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