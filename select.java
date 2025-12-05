public class select {
    public static void Select(int[] arr)
    {
        int n=arr.length;
        for (int i=0;i<n;i++){
            int minimum=i;

            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minimum]){
                    minimum=j;

                }
                int temp=arr[minimum];
                arr[minimum]=arr[i];
                arr[i]=temp;


            }
            
        }}
    public static void main(String args[]){
        int [] arr={10,5,7,8,4,2};
        Select(arr);
        System.out.println("sorted");
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
    


