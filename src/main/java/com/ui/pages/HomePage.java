package com.ui.pages;

public class HomePage {

	public HomePage() {
	}

	public static void main(String[] args) {

		String str = "Test Data   pal";
		char[] charArray = str.toCharArray();
		char[] result = new char[str.length()];
		// System.out.println(isPallindrome(str));
		// System.out.println(charArray);

		int left = 0, right = str.length() - 1;
		while (left <= right) {
			if (charArray[left] == ' ') {
				result[left] = ' ';
			}
			left++;

		}
		System.out.print("Result:");
		System.out.println(charArray);

		left = 0;
		right = str.length() - 1;

		while (right>=0) {
			if (charArray[right] == ' ' )
			{
				while(charArray[right]==' ')
				{
					right--;
				}
				
				
			}
			
			else
			{
				while(result[left]==' ')
				{
					left++;
				}
				result[left]=charArray[right];
				left++;
				right--;
				
			}
			
			
		}
		System.out.print("Result:");
		System.out.println(result);

	}

	public static boolean isPallindrome(String str) {
		str = str.toLowerCase();
		int left = 0, right = str.length() - 1;
		while (left < right) {
			if (str.charAt(left) != str.charAt(right)) {
				return false;
			}
			left++;
			right--;

		}
		return true;
	}

}
