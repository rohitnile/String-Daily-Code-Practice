package string;

public class PrintOccurencesOfEachChar {

	public static void main(String[] args) {
		String s = "HelloSkillio";
		
		for(int i=0; i<s.length(); i++){
			char  ch = s.charAt(i);
			int count = 0;
			
			if(s.indexOf(ch) != i) {
				continue;
			}
			
			for(int j=0; j<s.length(); j++) {
				if(ch == s.charAt(j)) {
					count++;
				}
			}
			
			System.out.print(ch+""+count);
		}

	}

}
