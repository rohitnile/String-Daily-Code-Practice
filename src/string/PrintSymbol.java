package string;

public class PrintSymbol {

	public static void main(String[] args) {
		String s = "#Hello@Skillio%Pune&";
            
		for(int i=0; i<s.length()-1; i++) {
			char symbol = s.charAt(i);
			
			if(!Character.isLetter(symbol) && !Character.isDigit(symbol)) {
				System.out.println(symbol);
			}
		}
	}

}
