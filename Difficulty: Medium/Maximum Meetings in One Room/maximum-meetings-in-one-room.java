import java.util.*;

class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        int n = s.length;
        int[][] meetings = new int[n][3];

        // Store start, end and original 1-based meeting number
        for (int i = 0; i < n; i++) {
            meetings[i][0] = s[i];
            meetings[i][1] = f[i];
            meetings[i][2] = i + 1;
        }

        // Sort by ending time; if equal, sort by smaller original index
        Arrays.sort(meetings, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        ArrayList<Integer> ans = new ArrayList<>();
        int lastEnd = -1;

        // Select maximum non-overlapping meetings
        for (int i = 0; i < n; i++) {
            if (meetings[i][0] > lastEnd) {
                ans.add(meetings[i][2]);
                lastEnd = meetings[i][1];
            }
        }

        // Sort the selected indices in increasing order
        Collections.sort(ans);

        return ans;
    }
}
