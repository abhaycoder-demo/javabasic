import java.util.*;
public class arry {
 

    
/*  int marks []=new int[100];

marks[0]=sc.nextInt();
marks[1]=sc.nextInt(); 
marks[2]=sc.nextInt();

System.out.println("phy:" + marks[0]);
System.out.println("chem:" + marks[1]);
System.out.println("math:" + marks[2]); */




 /* public static int linearsearch( int[] numbers ,int key){  \program of linear search]

 for(int i = 0; i<numbers.length;i++){
 if (numbers[i] == key ) {
     return i;
 }
 
 
 }
 return -1;
 }
 public static void main(String[] args) {
     int number[]={2,4,6,8,10}; 
     int key=6;
 
     int index= linearsearch(number , key);
     if (index== -1) {
         System.out.println("not found");
     }else{
         System.out.println("key is at index:" +index);
     }
 }
 }


                 
                                 linear search largest number program in array */ 
                    
                    

/* public static int getlargest(int[] numbers) {
int largest= Integer.MIN_VALUE;
for(int i=0;i<numbers.length;i++){
if (largest<numbers[i]) {
    largest=numbers[i];
}

}
return largest;
}
public static void main(String[] args) {
    int numbers[]={1,2,3,3,4,7,8,9};
System.out.println("largest value is:" + getlargest(numbers));
} */ 

     
                                    /* program for binary search */  


/* public static int binarySearch(int[] number, int key) {
    int start = 0;
    int end = number.length - 1; // Correct length usage
    
    while (start <= end) {
        int mid = (start + end) / 2; // Correct calculation for mid
        
        if (number[mid] == key) {
            return mid; // Return the index when the key is found
        } else if (number[mid] < key) {
            start = mid + 1; // Search the right half
        } else {
            end = mid - 1; // Search the left half
        }
    }
    return -1; // Return -1 if the key is not found
}

public static void main(String[] args) {
    int[] number = {2, 3, 4, 5, 6, 7, 8, 9, 10};
    int key = 39;

    // Calling the binarySearch method
    int result = binarySearch(number, key);
    
    // Printing the result
    
        System.out.println("Index for key is: " + result); //  */



                                   /* program for reverse in binary search  */


/* 
public static void reverse( int [] numbers) {
int start=0; int end= numbers.length -1;;
while (start<end) {
    int temp=numbers[end];
    numbers[end]= numbers[start];
    numbers[start]=temp;
    start++;
    end--;
}
}

public static void main(String[] args) {
    int numbers[]={1,2,3,5,6,};
    reverse(numbers);  
for(int i = 0;i<numbers.length;i++){
    System.out.print(numbers[i] + " ");
}
System.out.println();
}    */


                                   /* program for print pairs in array */



}








































    

        














































































