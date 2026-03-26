public class buble_sort {
    public static void main(String[] args){

        int[] arr={2,6,8,4,2,2,54,7,8};
        int n=arr.length;
        int i,j,temp;
        for(i=0;i<n;i++){
            for (j=i;j<n;j++){
                if(arr[i]>arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }

        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]);
        }
    }
}
