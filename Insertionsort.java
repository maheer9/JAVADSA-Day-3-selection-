public class Insertionsort {
    public static void insertion(int[] arr){
        int n=arr.length;
        for (int i = 1; i< n; i++) {
            int min=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>min){
                arr[j+1]=arr[j];
                j=j-1;
            }
        arr[j+1]=min;
            
        }
    }
    

    public static void main(String args[]){
        int arr[]={3,4,5,7,6,2,1,9,8};
       for(int j:arr){
            System.out.println(j+" ");
       }
       insertion(arr);
         System.out.println("after sort:");
         for(int i:arr){
            System.out.println(i+" ");

    }
}

    
}
