package Test1;
import java.util.*;
public class Array{
	void fun(int[] arr,int k)
	{
		int start=0;
		int smallest=Integer.MAX_VALUE;
		int window_sum=0;
		for(int i=0;i<k;i++)
		{
			window_sum+=arr[i];
		}
		for(int i=k;i<arr.length;i++)
		{
			window_sum+=arr[i]-arr[i-k];
			if(window_sum<smallest) {
				smallest=window_sum;
				start=i-k+1;
			}
		}
		System.out.println("Minimum total cost is : "+smallest);
		System.out.println("Start index is : "+start+" End index is : "+(start+k-1));
	}
	public static void main(String[] args) 
	{
		int arr[]= {5,2,6,1,3,2,4};
		int k=3;
		Array a=new Array();
		a.fun(arr,k);
	}
}
