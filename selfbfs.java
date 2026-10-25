// *FOR AI LAB*
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;
//*ask bhaiya why util.* doesnt work*
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val=val;
    }
}
public class selfbfs {
   public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        
        if (root == null) {
            return result;
        }
        // now i will take a queue for the main part:
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize=queue.size(); //making sure level size is being considered and it will be queues size.
            // now ab currentlevel ka kaam karenge pehle 
            List<Integer> currentLevel = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                currentLevel.add(currentNode.val);
                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }
            result.add(currentLevel);
        }
        return result;
    }
    // agar output chahiye toh psvm method mein TreeNode root= new TreeNode karke we can do.
    public static void main(String[] args) {
        selfbfs object1 = new selfbfs();// creating a object for this run
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        List<List<Integer>> result = object1.levelOrder(root);
        System.out.println(result);
        for (int i = 0; i < result.size(); i++) {
            System.out.println("Level " + i + ": " + result.get(i)); // showing indivual level ke elements
        }
        
    }
}
