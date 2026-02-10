// given an array count no. of array at least one element greater than itself ..

public class Maximum{
    public static void main(String[] args){
        int[] arr={10,20,20,30};
        int n = arr.length;
        int Max = arr[0];
        int CountMax = 0;
        for(int i=1; i<n; i++){
            if(arr[i]>Max){
                Max=arr[i];
            }
        }
        for(int i=0; i<n; i++){
            if(arr[i]==Max){
                CountMax++;
            }
        }
        int result= n-CountMax;
        System.out.println("Count of elements: " + result);
    }
}