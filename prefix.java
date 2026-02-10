/*Ques2.  read the array and add the length create the prefix array of the given array initialize
the count=0 calculate the left sum calculate the right sum */

public class prefix{
    public static void main(String[] args){
        int[]arr={1,3,5,2,2};
        int n=arr.length;
        int[]pref=new int[n];
        pref[0]=arr[0];
        for(int i=1; i<n; i++){
            pref[i]=pref[i-1]+ arr[i];
        }
        int totalSum=pref[n-1];
        int count=0;
        for(int i=0; i<n; i++){
            int leftSum=(i==0)?0:pref[i-1];
            int rightSum= totalSum-pref[i];
            if(leftSum==rightSum){
                count++;
            }
        }
        System.out.println("Count= " + count);
    }
}