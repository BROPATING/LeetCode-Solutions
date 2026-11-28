class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        ArrayList<Integer> crr = new ArrayList<>();
        crr.add(intervals[0][0]);
        crr.add(intervals[0][1]);
        res.add(crr);
        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0] <= crr.get(1)){
                crr.set(1, Math.max(crr.get(1), intervals[i][1]));
            } else {
                ArrayList<Integer> next = new ArrayList<>();
                next.add(intervals[i][0]);
                next.add(intervals[i][1]);
                res.add(next);
                crr = next;
            }
        }
        int[][] ans = new int[res.size()][2];
        for (int i = 0; i < res.size(); i++) {
            ans[i][0] = res.get(i).get(0);
            ans[i][1] = res.get(i).get(1);
        }
        return ans;
    }
}