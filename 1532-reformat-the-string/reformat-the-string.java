
class Solution {
    public String reformat(String s) {
        int digit = 0;
        int character = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                digit++;
            }
            else if (Character.isLetter(ch)) {
                character++;
            }
        }
        if (digit > character + 1 || character > digit + 1) {
              return "";
         } 
        StringBuffer sb1 = new StringBuffer();
        StringBuffer sb2 = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                sb1.append(ch);
            }
            else if (Character.isDigit(ch)) {
                sb2.append(ch);
            }
        }

        // Create result array
        char[] ch1 = new char[s.length()];

        int j = 0;
        int k = 0;

        // If letters are more, start with letters
        if (character >= digit) {

            for (int i = 0; i < ch1.length; i += 2) {
                ch1[i] = sb1.charAt(j++);
            }

            for (int i = 1; i < ch1.length; i += 2) {
                ch1[i] = sb2.charAt(k++);
            }

        }
        // If digits are more, start with digits
        else {

            for (int i = 0; i < ch1.length; i += 2) {
                ch1[i] = sb2.charAt(j++);
            }

            for (int i = 1; i < ch1.length; i += 2) {
                ch1[i] = sb1.charAt(k++);
            }
        }

        return new String(ch1);
    }
}
