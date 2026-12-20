class Solution {
    public int[][] merge(int[][] intervals) {

        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }

        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[0], b[0]));
        
        int n = intervals.length;
        

        List<int[]> arr = new ArrayList<>();
        
        int[] curr = intervals[0];

        for(int i=1; i<n; i++){
            if(curr[1] >= intervals[i][0]){
                curr[1] = Math.max(curr[1], intervals[i][1]);
                
            }
            else{
                arr.add(curr);
                curr = intervals[i];
            }
        }
        arr.add(curr);

        return arr.toArray(new int[arr.size()][]);

    }
}
