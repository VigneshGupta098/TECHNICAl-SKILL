// Given an array count number of element having atleast one element greater than itself.
package PracticeQuestions;
public class question{
    public static void main(String[] args) {
        int [] arr = {1,5,4,3,2};
        int count = 0;
        int max = arr[0];
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        for(int i=0; i<arr.length;i++){
            if(arr[i]!=max){
                count = count+1;
            }
        }
        System.out.println(count);

    }
}
// Observation::
// 1: For every maximum element there won't be any element greater than itself.
// 2: After finding max we have to count how many max are there and then subtract it from array length to count.
// Pseudocode::
// Step1: Iterate and find the mximum element from the array.
// Step2: Iterate and get the number of element that are not equal to maximum.
// Step3: Increment the count.
