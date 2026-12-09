class Solution {
    public void duplicateZeros(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            result.add(arr[i]);

            if (arr[i] == 0) {
                result.add(0);
            }
        }
        for(int i = 0; i < arr.length; i++) {
            arr[i] = result.get(i);
        }
    }
}