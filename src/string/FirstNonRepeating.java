package string;

public class FirstNonRepeating {

	public static void main(String[] args) {
		String s = new String("aabbccdefa");
		
		for(int i=0; i<=s.length()-1; i++) {
			if(s.charAt(i) == s.charAt(i+1)) {
				char ch = s.charAt(i);
			}else {
				System.out.println(s);
			}
		}

	}

}
