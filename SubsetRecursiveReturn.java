import java.util.ArrayList;
import java.util.List;

public class SubsetRecursiveReturn {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println(getSubsetList(new ArrayList<>(), arr, 0));
    }

    static List<List<Integer>> getSubsetList(List<Integer> p, int[] up, int index) {
        if (index == up.length) {
            List<List<Integer>> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        // Branch 1: Include the element
        List<Integer> leftSubset = new ArrayList<>(p);
        leftSubset.add(up[index]);
        List<List<Integer>> leftResult = getSubsetList(leftSubset, up, index + 1);

        // Branch 2: Exclude the element
        List<List<Integer>> rightResult = getSubsetList(p, up, index + 1);

        // Merge both choices together
        leftResult.addAll(rightResult);
        return leftResult;
    }
}