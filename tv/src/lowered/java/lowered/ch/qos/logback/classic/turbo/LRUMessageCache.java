package lowered.ch.qos.logback.classic.turbo;

/** ch.qos.logback.classic.turbo.LRUMessageCache */
public final class LRUMessageCache {
    public static final long serialVersionUID = 1L;
    public int cacheSize;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits((float) arg1);
                    i1 = 0x3faaaaab;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = 0x3f400000;
                    i2 = 1;
                    ((api.java.util.LinkedHashMap) self).$init(i0, Float.intBitsToFloat(i1), i2);
                    if (arg1 < i2) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.turbo.LRUMessageCache) self).cacheSize = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cache size cannot be smaller than 1";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.java.util.LinkedHashMap) self).$parent$clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getMessageCountAndThenIncrement(Ljava/lang/String;)I */
    public static int getMessageCountAndThenIncrement(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o1 = ((api.java.util.LinkedHashMap) self).$parent$get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.java.lang.Integer.valueOf(i0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.java.lang.Integer) o1).intValue();
                        i0 = i0 + 1;
                        o0 = api.java.lang.Integer.valueOf(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.AbstractMap) self).$parent$put(arg1, o0);
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    return iA1;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeEldestEntry(Ljava/util/Map$Entry;)Z */
    public static int removeEldestEntry(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.AbstractMap) self).size();
                    i0 = ((api.ch.qos.logback.classic.turbo.LRUMessageCache) self).cacheSize;
                    if (iA1 <= i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }
}
