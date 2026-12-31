/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 class Tuple {
    TreeNode node;
    int row;
    int col;

    public Tuple(TreeNode node, int row, int col) {
        this.node = node;
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        // Column -> Row -> PriorityQueue of node values
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map
                = new TreeMap<>();

        // BFS queue
        Queue<Tuple> q = new LinkedList<>();

        q.offer(new Tuple(root, 0, 0));

        // Step 1: Traverse the tree using BFS
        while (!q.isEmpty()) {

            Tuple tuple = q.poll();

            TreeNode node = tuple.node;
            int row = tuple.row;
            int col = tuple.col;

            // Create column if it doesn't exist
            if (!map.containsKey(col)) {
                map.put(col, new TreeMap<>());
            }

            // Create row if it doesn't exist
            if (!map.get(col).containsKey(row)) {
                map.get(col).put(row, new PriorityQueue<>());
            }

            // Store node value
            map.get(col).get(row).offer(node.val);

            // Add left child
            if (node.left != null) {
                q.offer(new Tuple(node.left, row + 1, col - 1));
            }

            // Add right child
            if (node.right != null) {
                q.offer(new Tuple(node.right, row + 1, col + 1));
            }
        }

        // Step 2: Build the final answer
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {

            List<Integer> columnList = new ArrayList<>();

            for (PriorityQueue<Integer> nodes : rows.values()) {

                while (!nodes.isEmpty()) {
                    columnList.add(nodes.poll());
                }
            }

            result.add(columnList);
        }

        return result;
    
    }
}