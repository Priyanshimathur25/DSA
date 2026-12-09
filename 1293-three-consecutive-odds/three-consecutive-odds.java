class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
    int i=0;
    while(i<arr.length-2){
        int j=i+1;
        int k=i+2;
        if(arr[i]%2!=0 && arr[j]%2!=0 && arr[k]%2!=0){
            return true;
        }
        else{i++;}
    }
    return false;   
    }
}