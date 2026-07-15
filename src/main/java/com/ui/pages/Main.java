package com.ui.pages;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) {

		//System.out.println(firstNonConsecutiveNumber(new int[] { 1,42,3}));
		//System.out.println(Arrays.toString(findLeaderNumber(new int[] {1,200,43,54,67,-4,-8})));
		//System.out.println(Arrays.toString(reverseArrayInPlace(new int[] {1,200,43,54,67,-4,-8})));
		//System.out.println(Arrays.toString(shiftNumberToRight(new int[] {1,200,43,1,54,1,67,-4,-8},200)));
	
	
	}
	
	
	public static int[] findSecondMinAndMax(int[] a)
	{
		if(a==null || a.length==0)
		{
			System.out.println("No element in array!");
			return null;
		}
		int max=Integer.MIN_VALUE;
		int secondMax=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		int secondMin=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			
		}
		
		
		return null;
	}
	
	public static int[] shiftNumberToRight(int[]a,int numberToShift)
	{
		int left=0,right=a.length-1;
		while(left<right)
		{
			if(a[left]==numberToShift)
			{
				while(a[right]==numberToShift)
				{
					right--;
				}
				int temp=a[left];
				a[left]=a[right];
				a[right]=temp;
				left++;
				
			}
			left++;
		}
		return a;
	}
	
	
	public static int[] reverseArrayInPlace(int[] a)
	{
		int right=a.length-1,left=0;
		while(left<right)
		{
			int temp=a[left];
			a[left]=a[right];
			a[right]=temp;
			left++;
			right--;
		}
		return a;
	}
	
	public static int[] findLeaderNumber(int[] a)
	{
		int length=a.length;
		int maxFromRight=Integer.MIN_VALUE;
		int[] leaders=new int[0];
		for(int i=length-1;i>=0;i--)
		{
			if(a[i]>maxFromRight)
			{
				maxFromRight=a[i];
				leaders=Arrays.copyOf(leaders, leaders.length+1);
				leaders[leaders.length-1]=a[i];
			}
		}
		return leaders;
	}
	
	
	
	
	
	
	
	
	
	

	public static int firstNonConsecutiveNumber(int[] A) {
		Arrays.sort(A);
		System.out.println(Arrays.toString(A));
		Set<Integer> set = new HashSet<>();

		for (int a : A) {
			set.add(a);
		}

		for (int i = 0; i < A.length - 1; i++) {
			if (A[i + 1] - A[i] != 1) {
				return A[i] + 1;
			}

		}
		return -1;

	}
}
