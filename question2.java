// given an integer a of size n in one second you can increase the value of one element by 1 find the minimum time in second to make all the elements of the array.
package DSATECH;
public class question2{
    public static void main(String args[]){
        int [] arr ={2,4,1,3};
        int count=0;
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }

        }
        for(int i=0;i<arr.length;i++){
            while(arr[i]<max){
                count++;
                arr[i]+=1;

            }
        }
        System.out.println(count);



    }
    
}

// Observation:
// To minimize the time,make all element equal to the maximun element in the array.

// Pseudocode:
// 1:find the maximum element in the array.
// 2:for every element calculate how much it needs to be increased to reach the maximum.
// 3:Sum all those differences.