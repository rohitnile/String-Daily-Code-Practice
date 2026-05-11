package string;

public class RemoveDuplicate {

	public static void main(String[] args) {
		String s = new String("Programming");
		
		String result = "";
		for(int i=0; i<=s.length()-1; i++) {
			char ch = s.charAt(i);
			
			if(result.indexOf(ch) == -1) {
				result += ch;
			}
		}
		System.out.println(result);
	}

}
