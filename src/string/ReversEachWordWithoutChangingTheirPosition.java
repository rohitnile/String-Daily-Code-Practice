package string;

public class ReversEachWordWithoutChangingTheirPosition {

	public static void main(String[] args) {
		String s = "Hello my name iS Rohit";

		String parts[] = s.split(" ");

		
		for (int i = 0; i <= parts.length-1; i++) {
			 String words = parts[i];
			 String reversWord = "";
			 
			 for(int j=words.length()-1; j>=0; j--) {
				 reversWord += words.charAt(j);
			 }
			 System.out.println(reversWord);
			}		
	}

}
