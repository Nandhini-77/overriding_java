
import java.util.Arrays;

public class FirstDiff {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 25, 30, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First Difference Index: " + result);

        byte[] a = {10, 20};
        byte[] b = {10, 20, 30};

        System.out.println("Prefix Difference: " + firstDiffIndex(a, b));
    }
}
