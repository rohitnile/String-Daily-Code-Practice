package string;

public class CountVowels {

	public static void main(String[] args) {
		String s = "HEllo SkillIo";
		
		int count = 0;
		
		for(int i=0; i<=s.length()-1; i++) {
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u') {
				count++;				
			}
			if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U') {
				count++;				
			}
			
		}
		System.out.println(count);

	}

}
