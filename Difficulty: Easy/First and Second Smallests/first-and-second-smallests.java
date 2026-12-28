class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        int min=Integer.MAX_VALUE;
        int sec=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                sec=min;
                min=arr[i];
            }else if(arr[i]>min && arr[i]<sec){
                sec=arr[i];
            }
        }
        if(sec==Integer.MAX_VALUE){
            return new ArrayList<>(Arrays.asList(-1));
        }
        return new ArrayList<>(Arrays.asList(min, sec));
    }
}
