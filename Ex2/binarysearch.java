package labexercise_531;

import java.util.Scanner;
public class binarysearch {
public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	int n,key;
	System.out.print("Enter number of elements:");
	n=sc.nextInt();
	int arr[]=new int[n];
	System.out.println("Enter sorted elements:");
	for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
	System.out.print("Enter elements to search");
	key=sc. nextInt();
	int low=0,high =n-1,mid;
	boolean found=false;
	while(low<=high) {
		mid=(low+high)/2;
		if(arr[mid]==key) {
			System.out.println("Element found at position"+(mid+1));
			found=true;
			break;
		}
		else if(arr[mid]<key)
			low=mid+1;
		else
			high=mid-1;
	}
	if(!found)
		System.out.println("Element not found");
	sc.close();

}
}	


