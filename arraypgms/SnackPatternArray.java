package com.jsp.arraypgms;

public class SnackPatternArray {

	public static void main(String[] args) {
		
		int[][]	a=snackPattern(6);
		for(int[] temp:a)
		{
			for(int n:temp)
			{
				System.out.print(n+"\t");
			}
			System.out.println();
		}

	}

	static int[][] snackPattern(int size)
	{
		int[][] a=new int[size][size];
		int r=-1,c=0;
		String dir="Down";
		for(int i=1;i<=size*size;i++)
		{
			switch(dir)
			{
						
			case "Down":
				a[++r][c]=i;
				if(r==size-1)
					dir="UpRight";
				break; 
				
			case "UpRight":
				a[r][++c]=i;
				dir="Up";
				break;
								
//			case 'l':
//				a[r][--c]=i;
//				if(r+c==size-1)
//					dir='u';
//				break;
				
			case "Up":
				a[--r][c]=i;
				if(r+c==c)
					dir="DownUp";
				break;
				
			case "DownUp":
				a[r][++c]=i;
				dir="Down";
				break;
			
			}
		}
		return	a;
	}
		

}
