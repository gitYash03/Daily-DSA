import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class printing_subseuences {
    private int PS(ArrayList<Integer> arr, int ind, int len, ArrayList<Integer> curr) {
        int leftTotal = 0, rightTotal = 0;
        if (ind >= len) {
            System.out.println(curr);
            return 1;
        }
        curr.add(arr.get(ind));
        leftTotal = PS(arr, ind + 1, len, curr);
        curr.removeLast();
        rightTotal = PS(arr, ind + 1, len, curr);
        return leftTotal + rightTotal;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(1, 2, 3, 4));
        int total = 0;
        int len = arr.size();
        ArrayList<Integer> curr = new ArrayList<>();
        total = new printing_subseuences().PS(arr, 0, len, curr);
        System.out.println(total);
    }
}
