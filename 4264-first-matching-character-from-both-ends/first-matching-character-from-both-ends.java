import java.util.*;
class Solution {
    public int firstMatchingIndex(String s) {
        int length=s.length();
        int left=0;
        int right=s.length()-1;
        if(length%2!=0){
            while(left<=right){
                if(s.charAt(left)==s.charAt(right)){
                    return left;
                }
                left++;
                right--;
            }
        }
        else{
            while(left<=right){
                if(s.charAt(left)==s.charAt(right)){
                    return left;
                }
                left++;
                right--;
            }
        }
        return -1;
    }
}