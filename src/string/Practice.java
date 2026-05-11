package string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Practice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		
		//reverse string
		String rev = "";
		for(int i=s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
		}
		
		System.out.println(rev);
		
		//Palindrom
		
		String reverse = "";
		
		for(int i=s.length()-1; i>=0; i--) {
			reverse += s.charAt(i);
			
		}
		
		if(s.equals(reverse)) {
			System.out.println("Palindrom");
		}else {
			System.out.println("Not Palindrom");
		}
		
		//count vowels consonant digit symbol
		
		int vowels = 0;
		int consonant = 0;
		int digit = 0;
		int symbol = 0;
		
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(s.charAt(i) == 'a' || s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u' ||
					s.charAt(i) == 'A' || s.charAt(i) == 'E' ||s.charAt(i) == 'I' ||s.charAt(i) == 'O' ||s.charAt(i) == 'U'   ) {
			vowels++;
		}else {
			consonant++;
		}
			
			if(Character.isDigit(ch)) {
				digit++;
			}else if(!Character.isDigit(ch) && !Character.isLetter(ch)) {
				symbol++;
			}
	
		}
		
		System.out.println("vowels = "+vowels);
		System.out.println("consonant = "+consonant);
		System.out.println("digit = "+ digit);
		System.out.println("symbol = "+symbol);
		
		
		//remove duplicate
		
		String dupli = "";
		
		for(int i=0; i<s.length()-1; i++) {
			
			char ch = s.charAt(i);
			
			if(dupli.indexOf(ch) == -1) {
				dupli += ch;
			}
		}
		
		System.out.println(dupli);
		
		//print occurences
		
		int count = 1;
		
		for(int i=0; i<s.length()-1; i++) {
			if(s.charAt(i) == s.charAt(i+1)) {
				count++;
			}else {
				System.out.println(s.charAt(i)+"="+count);
				count = 1;
			}
		}
		
		System.out.print(s.charAt(s.length()-1)+"="+count);
		
		
		//print occurences of each character
		
		for(int i=0; i<s.length(); i++) {
			
			char ch = s.charAt(i);
			int counts = 0;
			
			if(s.indexOf(ch) != i) {
				continue;
			}
			
			for(int j=0; j<s.length(); j++) {
				if(ch == s.charAt(j)) {
					counts++;
				}
			}
			
			System.out.print(ch+"="+counts+",");
		}
		
		
		System.out.println();
		//anagram
		
		String s1 = "listen";
		String s2 = "silent";
		
		char [] a = s1.toCharArray();
		char [] b = s2.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		if(Arrays.equals(a, b)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
		
		//reverse is word without changing position
		
		String string = "Hello my name is Rohit";
		
		String words[] = new String[string.length()-1];
		
		words = string.split(" ");
				
		for(int i=words.length-1; i>=0; i-- ) {
			System.out.print(words[i]+" ");
		}
		
		
		System.out.println();
		//first non repeating 
		
		for(int i=0; i<s.length(); i++) {
			boolean unique = true;
			
			for(int j=0; j<s.length(); j++) {
				if(i!=j && s.charAt(i) == s.charAt(j)) {
					unique = false;
					break;
				}
			}	
			
			if(unique) {
				System.out.println("First non-repeating letter = "+s.charAt(i));
				break;
			}
		}
		
	//occurences by using hashmap
        HashMap<Character, Integer> hm = new HashMap();
        
		for(char c : s.toCharArray()) {
			hm.put(c, hm.getOrDefault(c,0)+1);
			
		}
		
		System.out.println(hm);
		
		
		//first non repeating by using hashmap
		
		for(char c : s.toCharArray()) {
			if(hm.get(c) == 1) {
				System.out.println("First non-repeating = "+c);
				break;
			}
		}


	}

}
