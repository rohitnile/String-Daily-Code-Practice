package string;

public class PrintDigitFromString {

	public static void main(String[] args) {
		String s = "Hello123Ski5l8lio4";
        
		String digit = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if(Character.isDigit( ch)) {
				System.out.println( ch);
			}
		}
		

	}

}
