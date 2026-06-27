public class Subsequence {
    public static void main(String[] args) {
        subseq("", "abc");
    }

    static void subseq(String p, String up) {
        // Base Condition: When unprocessed string becomes empty, print the processed string
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        // Choice 1: Take/Include the character
        subseq(p + ch, up.substring(1));

        // Choice 2: Ignore/Exclude the character
        subseq(p, up.substring(1));
    }
}