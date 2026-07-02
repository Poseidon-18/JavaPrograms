public class Subseq_count {
    public static void main(String[] args) {
        int totalCount = subseq("", "abc");
        System.out.println("Total subsequences: " + totalCount);
    }

    static int subseq(String p, String up) {
        // Base Condition: When unprocessed is empty, we found 1 valid subsequence
        if (up.isEmpty()) {
            System.out.println(p);
            return 1; 
        }

        char ch = up.charAt(0);

        // Choice 1: Include the character and get the count from that branch
        int leftCount = subseq(p + ch, up.substring(1));

        // Choice 2: Exclude the character and get the count from that branch
        int rightCount = subseq(p, up.substring(1));

        // Return the sum of both choices back up the recursion tree
        return leftCount + rightCount;
    }
}