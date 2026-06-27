import java.util.ArrayList;

public class SubsequenceAscii {
    public static void main(String[] args) {
        // Example with a small string because ASCII adds many combinations
        subseqAscii("", "ab");
        System.out.println(subseqAsciiRet("", "ab"));
    }

    // Void return approach
    static void subseqAscii(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);

        subseqAscii(p + ch, up.substring(1));          // Choice 1: Take Char
        subseqAscii(p, up.substring(1));              // Choice 2: Ignore Char
        subseqAscii(p + (ch + 0), up.substring(1));    // Choice 3: Take ASCII value
    }

    // ArrayList return approach
    static ArrayList<String> subseqAsciiRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> first = subseqAsciiRet(p + ch, up.substring(1));
        ArrayList<String> second = subseqAsciiRet(p, up.substring(1));
        ArrayList<String> third = subseqAsciiRet(p + (ch + 0), up.substring(1));

        first.addAll(second);
        first.addAll(third);
        return first;
    }
}