class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int sum = 0;
        int max=0;
        for(int i = 0;i<k;i++){
            sum = sum+arr[i];
        }
        max = sum;
        for(int i=k;i<arr.length;i++){
            sum = sum -arr[i-k];
            sum = sum+arr[i];
            if(sum>max){
                max = sum;
            }
        }
        return (double) max/k;
    }
}