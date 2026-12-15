package lowered.com.fasterxml.jackson.core.util;

/** InternCache.java (com.fasterxml.jackson.core.util.InternCache) */
public final class InternCache {
    public static final int MAX_ENTRIES = 180;
    /** Lcom/fasterxml/jackson/core/util/InternCache; */
    public static Object instance;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Object; */
    public Object lock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.InternCache.$allocate();
        ((api.com.fasterxml.jackson.core.util.InternCache) o0).$init();
        api.com.fasterxml.jackson.core.util.InternCache.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0x3f4ccccd;
        i1 = 4;
        i2 = 180;
        ((api.java.util.concurrent.ConcurrentHashMap) self).$init(i2, Float.intBitsToFloat(i0), i1);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.fasterxml.jackson.core.util.InternCache) self).lock = o0;
        return;
    }

    /** intern(Ljava/lang/String;)Ljava/lang/String; */
    public static Object intern(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.AbstractMap) self).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = ((api.java.util.AbstractMap) self).size();
                    i1 = 180;
                    if (i0 < i1) { block = 10; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.util.InternCache) self).lock;
                    bridge.Runtime.lock(o0);
                case 4:
                    try {
                        i2 = ((api.java.util.AbstractMap) self).size();
                        if (i2 < i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.AbstractMap) self).clear();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
                case 10:
                    arg1 = ((api.java.lang.String) arg1).intern();
                    ((api.java.util.AbstractMap) self).put(arg1, arg1);
                    return arg1;
            }
        }
    }
}
