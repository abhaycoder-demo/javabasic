public class array2 {
/* public static void maxsubarrayssum(int[] numbers){
int currsum=0;
int maxSum  = Integer.MIN_VALUE;
 
for(int i = 0;i<numbers.length;i++){
int start=i;
for(int j=0;j<numbers.length;j++){
int end=j;
currsum=0;
for(int k=start;k<=end;k++){
    currsum+=numbers[k];
}
System.out.println(currsum);
if (maxSum < currsum) {
    maxSum=currsum;
}
}

}
System.out.println("max sum="+maxSum);

    }
    public static void main(String[] args) {
        int numbers[]={2,3,4,4,4,6};
maxsubarrayssum(numbers); there is many method to calculate max sumsubarray  but it enough and good method
time complexxity is o(n^3) */
 
                      /*   kadanes process to find maximum sum subarray */


/* public static void kadanes(int[] number){
    int ms = Integer.MIN_VALUE;
    int cs=0;
    for(int i=0;i<number.length;i++){
cs= cs+number[i];
if (cs<0) {
    cs=0;
}
ms =Math.max(cs, ms);
    }
    System.out.println("max subarray is ="+ ms);
}
public static void main(String[] args) {
    int number[]={-1,-2,-3,8,5,-3,-7};
    kadanes(number);
} 
    
traping rainwater=(WATER LEVELOF BAR-HIGHT OF BAR )*WIDTH OF BAR ;
*/

                        /* dsa most important question */



                        /*     public static int trappedrainwater(int[] height) {
        int n = height.length;

        int leftmax[] = new int[n];
        leftmax[0] = height[0];

        for (int i = 1; i < height.length; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i - 1]);
        }

        int rightmax[] = new int[height.length];
        rightmax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i + 1]);
        }

        int trappedrainwater = 0;

        for (int i = 0; i < n; i++) {
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trappedrainwater += waterlevel - height[i];
        }
        return trappedrainwater;
    }

    public static void main(String[] args) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println(trappedrainwater(height)); // Output will be printed here
    } */

    


                     /* by and stock sell */

/* profit= selling price-buying peice */



public static int sellingstocks(int [] prices){
int buyprice=Integer.MAX_VALUE;
int maxprofit=0;
for(int i=0;i<prices.length;i++){

    if (buyprice < prices[i]) {
        int profit=prices[i]-buyprice;
        maxprofit=Math.max(maxprofit, profit);
    }else{
        buyprice=prices[i];
    }
}
return maxprofit;
}

public static void main(String[] args) {
    int price[]={7,1,5,3,7,3};
   System.out.println( sellingstocks(price));
}
}

