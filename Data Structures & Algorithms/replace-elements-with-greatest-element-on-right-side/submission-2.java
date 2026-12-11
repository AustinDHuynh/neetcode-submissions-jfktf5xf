class Solution {
    public int[] replaceElements(int[] arr) {
        int max = arr[arr.length - 1];
        for(int i = arr.length - 1; i >= 0; i--){
            if(i == arr.length - 1){
                arr[i] = -1;
            } else{
                int tmp = arr[i];
                arr[i] = max;
                if(max < tmp){
                    max = tmp;
                }
                
            }
        }
        return arr;
    }
}