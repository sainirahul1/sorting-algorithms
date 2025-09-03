public class Main {
  //program for the selection sort
public static void selection_sort(int[] arr,int n){
for(int i=0;i<=n-1;i++){
int min=i;
for(int j=i+1;j<n;j++){
if(arr[j]<arr[min]){
min=j;
}
}
int temp=arr[min];
arr[min]=arr[i];
arr[i]=temp;
}
}
public static void bubble_sort(int[] arr,int n){
  //program for the bubble sort
for(int i=n-1;i>=1;i--){
int swapped=0;
for(int j=0;j<i;j++){
if(arr[j]>arr[j+1]){
int temp=arr[j+1];
arr[j+1]=arr[j];
arr[j]=temp;
swapped=1;
}
}
if(swapped==0){
break;
}
}
}
//program for the insertion sort
public static void insertion_sort(int[] arr,int n){
for(int i=0;i<=n-1;i++){
int j=i;
while(j>0 && arr[j-1]>arr[j]){
int temp=arr[j-1];
arr[j-1]=arr[j];
arr[j]=temp;
j--;
}
}
}
  public static void main(String[] args) {
    int n=6;
    int[] arr={12,45,1,6,1223,24};
  // selection_sort(arr,n);
    //bubble_sort(arr,n);
    insertion_sort(arr,n);
    for(int i=0;i<n;i++){
    System.out.print(arr[i]+" ");
    }
  }
}

// program for bubble sort
class Solution {
    public int[] bubbleSort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {  // ascending
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }
}

//selection sort
class Solution {
    public int[] selectionSort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIndex]) {  // find smallest
                    minIndex = j;
                }
            }
            // swap smallest with nums[i]
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }
        return nums;
    }
}
