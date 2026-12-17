import java.util.*;
class Solution {
    public int balancedStringSplit(String s) {
        int count=0;
        int start=0;
        	for(int i=0;i<s.length();i++) {
		for(int j=start+1;j<=s.length();j++) {
			String sub=s.substring(start,j);
			HashMap<Character, Integer>map=new HashMap<>();
			for(int x=0;x<sub.length();x++) {
			char ch=sub.charAt(x);
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else
			map.put(ch, 1);
		}
			int val1=map.getOrDefault('R',0);
			int val2=map.getOrDefault('L',0);
			if(val1==val2&&val1>0) {
				count++;
                start =j;
                    break;
			}
		}
	}
    return count;
    }
}