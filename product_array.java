/*Given an array of integer A find and return the product array of the same size where the Ith 
element of the array will be equal to the product of all elements divided by the Ith element
of the array. */

public class product_array{
    public static void main(String[] args){
        int[] A={1,2,3,4};
        int n=A.length;
        int product=1;
        for(int i=0; i<n; i++){
            product= product*A[i];
        }
        int[]p=new int[n];
        for(int i=0; i<n; i++){
            p[i]=product/A[i];
        }
        for(int i=0; i<n; i++){
            System.out.println(p[i] + " ");
        }
    }
}