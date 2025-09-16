package com.jsp.stringpgms;

public class SeparateString {

	public static void main(String[] args) {
		String str="r1A2h3u4l5";
		System.out.println(separateString(str));
	}
//	static String separateString(String s) {
//		char[] a=s.toCharArray();
//		
//		int i=0;
//		int j=a.length;
//		
//		char[] alphabet=new char[10];
//		int[] number=new int[10];
//		
//		int index=0;
//		
//		while(i<j)
//		{
//			if ((a[i]>='a' && a[i]<='z') || (a[i]>='A' && a[i]<='Z'))
//			{
//				alphabet[index]=a[i];
//			}
//			else if (a[i]>='0' && a[i]<='9')
//			{
//				number[index]=a[i];
//			}
//			index++;
//			i++;
//		}
//		return new String(alphabet) + new String(number);
//		
//	}
	
	static String separateString(String s) {
		char[] a=s.toCharArray();
		
		int i=0;
		int j=a.length;
		String alphabet="",number="";
		while(i<j)
		{
			if ((a[i]>='a' && a[i]<='z') || (a[i]>='A' && a[i]<='Z'))
			{
				alphabet+=a[i];				
			}
			else if (a[i]>='0' && a[i]<='9')
			{
				number+=a[i];
			}
			i++;
		}
		String s3=alphabet+number;
		return s3 ;
		
	}

}
