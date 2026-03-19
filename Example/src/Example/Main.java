package Example;

public class Main {
	public static void main(String[] args) {
		String a="hello";
		for(int i=a.length()-1;i>=0;i--) {
			System.out.print(a.charAt(i));
			
		}
		System.out.println();
		
		String s ="madam";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
			}
		if(s.equals(rev)) {
		    System.out.println("Palindrome");	
		}
		else {
			System.out.println("not palindrome");
		}
		
		String d ="hello";
		int v=0,c=0;
		for(int i=0;i<d.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				v++;
			}
			else {
				c++;
			}
		}
		System.out.println("voweles = " +v);
		System.out.println("Consonants = " +c);
		
		String e="hello";
		for(int i=0;i)
			
		
		}
	}


