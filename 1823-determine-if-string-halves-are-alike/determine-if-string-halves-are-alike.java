import java.util.*;
class Solution {
    public boolean halvesAreAlike(String s) {
    int size=s.length();

	int lcount=0;
	int rcount=0;
	for(int i=0;i<size/2;i++) {
		char ch=s.charAt(i);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
			lcount=lcount+1;
		}
	}
	for(int i=size/2;i<size;i++) {
		char ch=s.charAt(i);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
			rcount=rcount+1;
		}
	}
	if(lcount==rcount) {
		return true;
	}
    return false;
    }
}