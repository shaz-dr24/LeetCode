class Solution {
    public String firstPalindrome(String[] arr) {
        for(int i = 0; i < arr.length; i++) {
            if(isPalindrome(arr[i])) {
                return arr[i];
            }
        }
        return "";
    }
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}