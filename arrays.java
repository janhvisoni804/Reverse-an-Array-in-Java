import java.util.Scanner;
public class arrays{

    public static int[] reverse_array(int array[]){
        int start=0;
        int end=array.length-1;
        while(start<end){
            int temp=array[end];
            array[end]=array[start];
            array[start]=temp;
            start++;
            end--;
        }
        return array;
    }
    public static void main(String[] args) {
        int array[]={1,2,3,4,5,6,7,8,9,10};
        int[] ans=reverse_array(array);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}    