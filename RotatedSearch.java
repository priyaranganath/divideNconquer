public class RotatedSearch {

    public static int search(int arr[],int tar,int si,int ei){
        //base case
        if(si>ei){
            return -1;
        }
        int mid=si+(ei-si)/2;
        if(arr[mid]==tar){
            return mid;
        }

        // line 1
        if(arr[si]<=arr[mid]){
            //case a: si<tar<mid
            if(arr[si]<=tar && tar<=arr[mid]){
                return search(arr,tar,si,mid-1);
            }
            //case b:tar >mid
            else{
                return search(arr,tar,mid+1,ei);
            }
        }
        else{
            //case c: tar > mid && tar<ei
            if(tar>=arr[mid] && tar<=arr[ei]){
                return search(arr,tar,mid+1,ei);
            }
            //case d: tar
            else{
                return search(arr,tar,si,mid-1);
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int tar=0;
        int target=search(arr,0,0, arr.length-1);
        System.out.println(target);
    }
}
