import java.util.*;
class Solution {
    public String truncateSentence(String s, int k) {
        int count=0;
        StringBuffer sb=new StringBuffer();
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch==' ') {
			count=count+1;
		}
	}
	int fin=count+1;
	if(k>=fin) {
		return s;
	}
	else {
		
		String []arr=s.split(" ");
		for(int i=0;i<k;i++) {
			if (i > 0) {
                sb.append(" ");
            }
			sb.append(arr[i]);
		}
		
	}
    return sb.toString();
    }
}