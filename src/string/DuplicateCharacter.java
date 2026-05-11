package string;

public class DuplicateCharacter {

	public static void main(String[] args) {
		String s = "Hello Skillio";
		
		String dupli = "";
		for(int i=0; i<s.length(); i++) {
			for(int j=i+1; j<s.length(); j++) {
				if(s.charAt(i)==s.charAt(j) && dupli.indexOf(s.charAt(i)) == -1) {
					dupli += s.charAt(j);
				}
			}
		}
		System.out.println(dupli);

	}

}
