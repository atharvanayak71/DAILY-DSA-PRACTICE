class Solution {
    public String reversePrefix(String s, int k) {
        char [] arr = s.toCharArray();
        int i=0;
        int j = k-1; 
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        return new String(arr);
    }
    public void swap(char [] arr, int a, int b){
        char temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}