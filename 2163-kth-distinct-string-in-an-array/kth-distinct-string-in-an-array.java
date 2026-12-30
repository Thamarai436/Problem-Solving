class Solution {
    public String kthDistinct(String[] arr, int k) {
        int step = 0;
        ArrayList<String> list = new ArrayList<>();
        int i , j;
        int[] f = new int[arr.length];
        for (i = 0; i < arr.length; i++) {
            int count = 1;
            if(f[i]!=0) continue;
            for (j = i + 1; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    count = 0;
                    f[j] = 1;
                }
            }
            System.out.print(count);
            if(count==1)
            list.add(arr[i]);
        }
        // System.out.println(list);
        if(list.size() < k) return "";
        return list.get(k-1);
    }
}