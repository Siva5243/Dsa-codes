package Siva;
import java.util.Scanner;
public class Hashing {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int k=sc.nextInt();
	System.out.println("key values"+k);
	int[] a=new int[k];
	int n=sc.nextInt();
	System.out.println("Tabel size"+n);
	for(int i=0;i<k;i++) {
		
		a[i]=sc.nextInt();
		
	}
for(int i=0;i<k;i++) {
		int index=a[i]%n;
		System.out.println("index:"+index);
	}
	   
	}
}

	


