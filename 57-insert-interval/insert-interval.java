class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        if (intervals.length == 0) {
    return new int[][] {newInterval};
}
        
        int n = intervals.length;

        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));

        boolean interval = false;
        for(int i=0; i<n; i++){
            if(list.get(i)[0] > newInterval[0]){
                list.add(i,newInterval);
                interval = true;
                break;
            }
        }
        if(!interval) list.add(newInterval);

        int[] curr = list.get(0);
        System.out.println(curr[0]);

        List<int[]> arr = new ArrayList<>();

        for(int i=1; i<list.size(); i++){
            if(curr[1] >= list.get(i)[0]){
                curr[1] = Math.max(curr[1],list.get(i)[1]);
            }
            else{
                arr.add(curr);
                curr = list.get(i);
            }
        }
        arr.add(curr);

        return arr.toArray(new int [arr.size()][]);

    }
}
