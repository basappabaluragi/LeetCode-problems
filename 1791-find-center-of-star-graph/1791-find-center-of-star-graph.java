class Solution {
    public int findCenter(int[][] edges) {
        // Check if the first node of edges[0] appears in edges[1]
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        // Otherwise, the second node of edges[0] must be the center
        return edges[0][1];
    }
}

        
 