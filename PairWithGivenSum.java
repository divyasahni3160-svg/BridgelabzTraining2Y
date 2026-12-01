import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {
    public static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> visited = new HashSet<>();
        for (int num : arr) {
            if (visited.contains(target - num)) {
                return true;
            }
            visited.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {0, -1, 2, -3, 1};
        int target = -2;
        System.out.println("Pair exists: " + hasPairWithSum(arr, target));
    }
}
