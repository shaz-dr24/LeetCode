import java.util.*;
class Solution {
    public int secondHighest(String s) {
        	int count=0;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(Character.isDigit(ch)) {
			count=count+1;
		}
	}
	int [] arr=new int[count];
	int j=0;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(Character.isDigit(ch)) {
			arr[j]=Character.getNumericValue(ch);
			j=j+1;
		}
	}
//	System.out.println(Arrays.toString(arr));
	HashSet<Integer>set=new HashSet<>();
	for(int i=0;i<arr.length;i++) {
		set.add(arr[i]);
	}
	
	int k=0;
	int [] finarr=new int[set.size()];
	for(int x: set) {
		finarr[k]=x;
		k++;
	}
	
    if(finarr.length==1||finarr.length==0){
        return -1;
    }

	int fmax=Integer.MIN_VALUE;
	int smax=Integer.MIN_VALUE;
	for(int i=0;i<set.size();i++) {
		if(finarr[i]>fmax) {
			smax=fmax;
			fmax=finarr[i];
		}
		else if(finarr[i]>smax&&finarr[i]!=fmax) {
			smax=finarr[i];
		}
	}
	return smax;
    }
}