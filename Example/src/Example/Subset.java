package Example;

public class Subset {
        public static void main(String[] args) {
        	int a[]= {1,2,3,4,5};
        	int b[]= {1,2,3};
        	int count=0;
        	for(int i=0;i<b.length;i++) {
        		for(int j=0;i<a.length;j++) {
        			if(b[i]==a[j]) {
        				count++;
        				break;
        			}
        		}
        	}
        	if(count==b.length)
        		System.out.println("Subset");
        	else
        		System.out.println("Not subset");
        	
        }
}
