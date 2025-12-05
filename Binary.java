public  class Binary {
    public static int firstoccurence(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        int count=0;
        for(int i=0;i<arr.length;i++){//mid=3,arr[mid]=3||mid=0+2=2->arr[mid]=3->
            int mid=(start+end)/2;
            if(arr[mid]==target){//end=3->count=3->end=2||
            count=mid;
            end=mid-1;
        }
        else if(arr[mid]<target)
        {

        }



    }
    return count;
}
    public static void main(String args[]){
        int arr[]={2,3,3,3,4,5,6};
        int target=3;
        System.out.println(firstoccurence(arr,target));
    }

}
 
