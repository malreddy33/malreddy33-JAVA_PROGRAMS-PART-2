public class insertion_sort {
    public static void main(String[] args){
        int[] arr={3,7,8,5,3,5,7,7,8};
        int m=arr.length;

        for (int i=1;i<m;i++){
            int key=arr[i];
            int j=i-1;

            while ( j>=0 && arr[j]>=key){
                arr[j+1]=arr[j];
                j--;
            }

            arr[j+1]=key;
        }
        for(int k=0;k<m;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
