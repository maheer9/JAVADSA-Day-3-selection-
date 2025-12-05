public class insertfor {
    public static void insertion(int[] arr){
        int n=arr.length;
        for (int i = 1; i< n; i++) {
            int min=arr[i];
            int j=i-1;
            
            for(;j>=0 && arr[j]>min;j--){
                //int arr[j]=0;
                arr[j+1]=arr[j];
                //j=j-1;
            }
            arr[j+1]=min;

            }
        //arr[j+1]=min;
            
        }
        public static void main(String args[]){
        int arr[]={3,4,5,7,6,2,1,9,8};
        System.out.println("before sort:");
       for(int j:arr){
            System.out.print(j+" ");
       }
       insertion(arr);
         System.out.print("after sort:");
         for(int i:arr){
            System.out.print(i+" ");

    }
}
}

    

