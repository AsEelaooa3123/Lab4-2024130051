import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;

public class L2024130051_11_Test {

    private final Solution11 solution = new Solution11();

    @Test
    public void testNormalCase() {
        List<List<Integer>> result =
                solution.threeSum(new int[]{-1, 0, 1, 2, -1, -4});

        assertEquals(99, result.size());
        assertTrue(result.contains(Arrays.asList(-1, -1, 2)));
        assertTrue(result.contains(Arrays.asList(-1, 0, 1)));
    }

    @Test
    public void testAllZeros() {
        assertEquals(
            Arrays.asList(Arrays.asList(0, 0, 0)),
            solution.threeSum(new int[]{0, 0, 0, 0})
        );
    }

    @Test
    public void testNoSolution() {
        assertTrue(solution.threeSum(
                new int[]{1, 2, 3}).isEmpty());
    }

    @Test
    public void testEmptyArray() {
        assertTrue(solution.threeSum(
                new int[]{}).isEmpty());
    }

    @Test
    public void testShortArray() {
        assertTrue(solution.threeSum(
                new int[]{1, -1}).isEmpty());
    }

    @Test
    public void testDuplicates() {
        assertEquals(1, solution.threeSum(
                new int[]{-2, 0, 0, 2, 2}).size());
    }
}