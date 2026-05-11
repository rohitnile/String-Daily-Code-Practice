package string;

public class Anagram {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		
		if(s1.length() != s2.length()) {
		    System.out.println("Not Anagram");
		    return;
		}
		
		int[] count = new int[256];
		
		for(int i=0; i<=s1.length()-1; i++) {
			count[s1.charAt(i)]++;
			count[s2.charAt(i)]--;
		}
		
		boolean isAnagram = true;
		
		for(int c : count) {
			if(c != 0) {
				isAnagram = false;
				break;
			}
		}
		
		if(isAnagram) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}

	}

}
