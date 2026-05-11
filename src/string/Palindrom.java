package string;

public class Palindrom {

	public static void main(String[] args) {
		String s = "madam";
		boolean palindrom = false;
		
		String rev = "";
		for(int i=s.length()-1; i>=0; i--) {
			
			rev+=s.charAt(i);
		}
		
		if(s.equals(rev)) {
			System.out.println("String is Palindrom");
		}else {
			System.out.println("Strinf is not Palindrom");
		}
		
		
	}

}
