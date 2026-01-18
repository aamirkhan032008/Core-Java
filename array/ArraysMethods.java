 package com.array;

  import java.util.Arrays;

   public class ArraysMethods 
  {
	public static void main(String[] args) 
	{
		int[] num= {5,4,3,2,1};
		
		System.out.println("1: "+"orginal Array: " +Arrays.toString(num));
		
		Arrays.sort(num);
		System.out.println("2: "+"Sorted Array: " + Arrays.toString(num));
		
		int [] copy=Arrays.copyOf(num, num.length);
		System.out.println("3: "+"Copied Array: " + Arrays.toString(copy));
		
		int[] rangeCopy=Arrays.copyOfRange(copy, 1, 4);
		System.out.println("4: "+"copy of range: " + Arrays.toString(rangeCopy));
		
		int []  filledArray=new int[5];
		Arrays.fill(filledArray, 10);
		System.out.println("5: "+"Filled Array: " + Arrays.toString(filledArray));
		
		boolean areEqual=Arrays.equals(num, copy);
		System.out.println("6: "+"numbers copy ? " + areEqual);
		
		int index=Arrays.binarySearch(num, 5);
		System.out.println("7: "+"index of 7: " + index);
		
		System.out.println("8: "+"Hash code of number is:" + Arrays.hashCode(num));
		
		String[] fruits = {"Apple","banana","mango"};
		System.out.println("9: "+"List: " + Arrays.asList(fruits));
		
		int[][] matrix= {{1,2},{3,4}};
		int[][] matrix2= {{1,2},{3,4}};
		System.out.println("10: "+"Deep toString: " + Arrays.deepToString(matrix));
		
		System.out.println("11: "+"Deep equal: " + Arrays.deepEquals(matrix, matrix2));
		
		int sum=Arrays.stream(num).sum();
		System.out.println("12: "+"sum usingh stream: "+ sum);
		
		int[] arr1= {1,2,3,4};
		int[] arr2= {1,2,9,4};
		System.out.println("13: "+"mismatch index: " + Arrays.mismatch(arr1, arr2));
		
		System.out.println("14: "+"compare arr1 and arr2: " + Arrays.compare(arr1, arr2));
		
    	}
 }
