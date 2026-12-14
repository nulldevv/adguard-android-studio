import androidx.collection.CircularArray;
import androidx.collection.LruCache;
import androidx.core.math.MathUtils;
import com.fasterxml.jackson.core.io.NumberInput;
import com.google.android.material.color.utilities.ColorUtils;
import java.util.ArrayDeque;
import java.util.Random;

/** Run on both linked Java output and code extracted from the Android packages. */
public class LoweredChecks {
    private static int checks;
    private static void test(boolean ok) {
        if (!ok) throw new AssertionError("Failed check " + (checks + 1));
        checks++;
    }

    private static void checkArray() {
        var queue = new CircularArray(2);
        var expected = new ArrayDeque<Integer>();
        var random = new Random(244);
        for (int i = 0; i < 500; ++i) {
            switch (expected.isEmpty() ? 0 : random.nextInt(6)) {
                case 0, 1 -> { queue.addFirst(i); expected.addFirst(i); }
                case 2, 3 -> { queue.addLast(i); expected.addLast(i); }
                case 4 -> test(expected.removeFirst().equals(queue.popFirst()));
                case 5 -> test(expected.removeLast().equals(queue.popLast()));
            }
            test(queue.size() == expected.size());
            if (!expected.isEmpty()) {
                test(queue.getFirst().equals(expected.getFirst()));
                test(queue.getLast().equals(expected.getLast()));
            }
        }
        queue.removeFromStart(4);
        queue.removeFromEnd(8);
        test(queue.size() == expected.size() - 12);
        queue.clear();
        test(queue.isEmpty());
    }

    public static void main(String[] args) {
        test(MathUtils.multiplyExact(21, -2) == -42);
        test(MathUtils.clamp(-2.5, 0, 1) == 0);
        test(MathUtils.clamp(5.5f, 0, 8) == 5.5f);
        try {
            MathUtils.addExact(Long.MAX_VALUE, 1L);
            throw new AssertionError("Expected overflow");
        } catch (ArithmeticException expected) { checks++; }
        checkArray();

        var cache = new LruCache(2);
        cache.put("x", 1);
        cache.put("y", 2);
        test(cache.get("x").equals(1));
        cache.put("z", 3);
        test(cache.get("y") == null);
        test(cache.evictionCount() == 1);
        cache.evictAll();
        test(cache.size() == 0);

        test(NumberInput.parseAsLong(" -9223372036854775808 ", 8) == Long.MIN_VALUE);
        test(NumberInput.parseAsLong("bad data", 73) == 73);
        test(NumberInput.parseAsInt(" +024 ", 8) == 24);
        test(NumberInput.parseAsDouble("1.125", 8.0) == 1.125);
        test(NumberInput.parseAsDouble("..", -3.0) == -3.0);
        test(NumberInput.inLongRange("9223372036854775807", false));
        test(!NumberInput.inLongRange("9223372036854775808", false));

        test(ColorUtils.argbFromRgb(12, 34, 56) == 0xff0c2238);
        test(ColorUtils.linearized(255) == 100.0);
        test(ColorUtils.delinearized(0.0) == 0);
        System.out.println(checks + " linked Java checks passed");
    }
}
