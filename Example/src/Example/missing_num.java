package Example;

public class missing_num {
	public static void main(String[] args) {
		int a[]= {1,2,3,5};
		int n=5;
		int sum=n*(n+1)/2;
		int total=0;
		for(int i=0;i<a.length;i++){
			total=total+a[i];
			}
		System.out.println("Missing number= " +(sum-total));
	}
}

