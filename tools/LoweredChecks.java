import androidx.collection.CircularArray;
import androidx.collection.LruCache;
import androidx.core.math.MathUtils;
import com.fasterxml.jackson.core.io.NumberInput;
import com.google.android.material.color.utilities.ColorUtils;
import java.util.ArrayDeque;
import java.util.Random;

/** Run directly against javac output and separately against code extracted from the APKs. */
public class LoweredChecks {
    private static int checks;
    private static void test(boolean ok) {
        if (!ok) throw new AssertionError("Failed check " + (checks + 1));
        checks++;
    }

    private static void checkArray() {
        var queue = new CircularArray<Integer>(2);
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

    private static void checkCapacityAndWraparound() {
        var queue = new CircularArray<Integer>(1);
        for (int i = 0; i < 32; ++i) queue.addLast(i);
        queue.removeFromStart(29);
        for (int i = 32; i < 100; ++i) queue.addLast(i);
        for (int i = 28; i >= 0; --i) queue.addFirst(i);
        for (int i = 0; i < 100; ++i) test(queue.get(i).equals(i));
        queue.removeFromEnd(95);
        queue.removeFromStart(-5);
        test(queue.size() == 5 && queue.popLast().equals(4));
        queue.clear();
        try {
            queue.popFirst();
            throw new AssertionError("Expected underflow");
        } catch (ArrayIndexOutOfBoundsException expected) { checks++; }
    }

    private static void checkCreationAndEviction() {
        var events = new java.util.ArrayList<String>();
        var cache = new LruCache<Object, Object>(4) {
            @Override
            public int sizeOf(Object key, Object value) {
                return value.toString().length();
            }

            @Override
            public Object create(Object key) {
                test(!Thread.holdsLock(this));
                if (key.equals("race")) {
                    put(key, "ok");
                    return "stale";
                }
                return null;
            }

            @Override
            public void entryRemoved(boolean evicted, Object key, Object oldValue, Object replacement) {
                test(!Thread.holdsLock(this));
                events.add(evicted + "/" + key + "/" + oldValue + "/" + replacement);
            }
        };
        test(cache.get("race").equals("ok"));
        test(cache.createCount() == 1 && cache.missCount() == 1);
        test(cache.size() == 2 && cache.get("race").equals("ok"));
        cache.put("x", "abc");
        test(cache.size() == 3 && cache.evictionCount() == 1);
        test(events.get(0).equals("false/race/stale/ok"));
        test(events.get(1).equals("true/race/ok/null"));
        cache.resize(1);
        test(cache.snapshot().isEmpty() && cache.maxSize() == 1);
    }

    private static void checkOverflow() {
        test(MathUtils.multiplyExact(Long.MIN_VALUE, 1L) == Long.MIN_VALUE);
        test(MathUtils.subtractExact(Long.MIN_VALUE + 1, 1) == Long.MIN_VALUE);
        test(Double.isNaN(MathUtils.clamp(Double.NaN, 0, 1)));
        for (Runnable op : new Runnable[] {
            () -> MathUtils.multiplyExact(Long.MIN_VALUE, -1L),
            () -> MathUtils.toIntExact(2147483648L),
            () -> MathUtils.decrementExact(Long.MIN_VALUE),
            () -> MathUtils.incrementExact(Integer.MAX_VALUE),
            () -> MathUtils.negateExact(Integer.MIN_VALUE)
        }) {
            try {
                op.run();
                throw new AssertionError("Expected overflow");
            } catch (ArithmeticException expected) {
                test("integer overflow".equals(expected.getMessage()));
            }
        }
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
        checkCapacityAndWraparound();
        checkCreationAndEviction();
        checkOverflow();

        var cache = new LruCache<String, Integer>(2);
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
        System.out.println(checks + " direct Java checks passed");
    }
}
