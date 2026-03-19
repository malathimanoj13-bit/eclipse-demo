package Example;

public class Method {
	static void myRole() {
		System.out.println("hello buddy");
		System.out.println("welcome");
		System.out.println("hello buddy");
		System.out.println("welcome");
	}
	static void add(int a,int b) {
		int c=a+b;
		System.out.println("value of c is:" +c);
	}
	static void addition(int a,int b,int c) {
		int d=a+b+c;
		System.out.println("value of d is:" +d);
	}
	static int sub(int a ,int v) {
		int e=a-v;
		return e;
	}
	static float div(int a,int c) {
		float v=a/c;
		return v;
	}
public static void main(String[] args) {
		myRole();
		add(10,12);
		addition(22,56,13);
		int k=sub(30,20);
		System.out.println("sub value is: " +k);
		System.out.println(sub(100,30));
		System.out.println(div(100,5));
	}
}
		
		
		
		
		
		
		
	


