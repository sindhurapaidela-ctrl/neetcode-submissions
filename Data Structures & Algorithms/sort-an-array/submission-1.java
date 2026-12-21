class Solution {
    public int[] sortArray(int[] arr) {
        merge(arr,arr.length);
        return arr;
    }
    public void merge(int arr[],int n){
        if(n<2)
         return;
       int mid = n/2;
       int left[] = new int[mid];
       int right[] = new int[n-mid];
       for(int i=0;i<mid;i++)
        left[i] = arr[i];
     for(int j=mid;j<n;j++)
       right[j-mid] = arr[j];
       merge(left,mid);
       merge(right,n-mid);
     mergesort(arr,left,right,mid,n-mid);

    }
public void mergesort(int arr[],int left[],int right[],int n,int m){
    int i=0,j=0,k=0;
    while(i<n && j<m){
        if(left[i]<right[j])
          arr[k++] = left[i++];
        else
         arr[k++] = right[j++];
    }
    while(i<n)
        arr[k++] = left[i++];
    while(j<m)
      arr[k++] = right[j++];
}
}