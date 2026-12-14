package lowered.ch.qos.logback.core.spi;

/** ch.qos.logback.core.spi.AbstractComponentTracker */
public abstract class AbstractComponentTracker {
    public static final boolean ACCESS_ORDERED = true;
    public static final long LINGERING_TIMEOUT = 10000L;
    public static final long WAIT_BETWEEN_SUCCESSIVE_REMOVAL_ITERATIONS = 1000L;
    /** Lch/qos/logback/core/spi/AbstractComponentTracker$RemovalPredicator; */
    public Object byExcedent;
    /** Lch/qos/logback/core/spi/AbstractComponentTracker$RemovalPredicator; */
    public Object byLingering;
    /** Lch/qos/logback/core/spi/AbstractComponentTracker$RemovalPredicator; */
    public Object byTimeout;
    public long lastCheck;
    /** Ljava/util/LinkedHashMap; */
    public Object lingerersMap;
    /** Ljava/util/LinkedHashMap; */
    public Object liveMap;
    public int maxComponents;
    public long timeout;

    /** buildComponent(Ljava/lang/String;)Ljava/lang/Object; */
    public abstract Object buildComponent(String arg1);

    /** isComponentStale(Ljava/lang/Object;)Z */
    public abstract boolean isComponentStale(Object arg1);

    /** processPriorToRemoval(Ljava/lang/Object;)V */
    public abstract void processPriorToRemoval(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = 0x7fffffff;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).maxComponents = i0;
        l0 = 1800000L;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).timeout = l0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        i1 = 32;
        i2 = 0x3f400000;
        i3 = 1;
        ((api.java.util.LinkedHashMap) o0).$init(i1, Float.intBitsToFloat(i2), i3);
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        i1 = 16;
        ((api.java.util.LinkedHashMap) o0).$init(i1, Float.intBitsToFloat(i2), i3);
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap = o0;
        l0 = 0L;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lastCheck = l0;
        o0 = api.ch.qos.logback.core.spi.AbstractComponentTracker$1.$allocate();
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker$1) o0).$init(self);
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byExcedent = o0;
        o0 = api.ch.qos.logback.core.spi.AbstractComponentTracker$2.$allocate();
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker$2) o0).$init(self);
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byTimeout = o0;
        o0 = api.ch.qos.logback.core.spi.AbstractComponentTracker$3.$allocate();
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker$3) o0).$init(self);
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byLingering = o0;
        return;
    }

    /** access$000(Lch/qos/logback/core/spi/AbstractComponentTracker;Lch/qos/logback/core/spi/AbstractComponentTracker$Entry;J)Z */
    public static int access$000(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) arg1).isEntryStale(arg2, arg3);
        return iA0;
    }

    /** access$100(Lch/qos/logback/core/spi/AbstractComponentTracker;Lch/qos/logback/core/spi/AbstractComponentTracker$Entry;J)Z */
    public static int access$100(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) arg1).isEntryDoneLingering(arg2, arg3);
        return iA0;
    }

    /** genericStaleComponentRemover(Ljava/util/LinkedHashMap;JLch/qos/logback/core/spi/AbstractComponentTracker$RemovalPredicator;)V */
    public static void genericStaleComponentRemover(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.LinkedHashMap) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    i1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$RemovalPredicator) arg3).isSlatedForRemoval(o0, arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) arg1).remove();
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o0).component;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).processPriorToRemoval(o0);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** getFromEitherMap(Ljava/lang/String;)Lch/qos/logback/core/spi/AbstractComponentTracker$Entry; */
    public static Object getFromEitherMap(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
                    o0 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
                    arg1 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    return arg1;
            }
        }
    }

    /** isEntryDoneLingering(Lch/qos/logback/core/spi/AbstractComponentTracker$Entry;J)Z */
    public static int isEntryDoneLingering(Object self, Object arg1, long arg2) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) arg1).timestamp;
                    l2 = 10000L;
                    l0 = l0 + l2;
                    iA1 = Long.compare(l0, arg2);
                    if (iA1 >= 0) { block = 2; continue; }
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

    /** isEntryStale(Lch/qos/logback/core/spi/AbstractComponentTracker$Entry;J)Z */
    public static int isEntryStale(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) arg1).component;
                    i0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).isComponentStale(o0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    l2 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) arg1).timestamp;
                    l4 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).timeout;
                    l2 = l2 + l4;
                    iA1 = Long.compare(l2, arg2);
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }

    /** isTooSoonForRemovalIteration(J)Z */
    public static int isTooSoonForRemovalIteration(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lastCheck;
                    l2 = 1000L;
                    l0 = l0 + l2;
                    i0 = Long.compare(l0, arg1);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lastCheck = arg1;
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** removeExcedentComponents()V */
    public static void removeExcedentComponents(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        long l1 = 0L;
        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
        l1 = 0L;
        o3 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byExcedent;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).genericStaleComponentRemover(o0, l1, o3);
        return;
    }

    /** removeStaleComponentsFromLingerersMap(J)V */
    public static void removeStaleComponentsFromLingerersMap(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
        o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byLingering;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).genericStaleComponentRemover(o0, arg1, o1);
        return;
    }

    /** removeStaleComponentsFromMainMap(J)V */
    public static void removeStaleComponentsFromMainMap(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
        o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).byTimeout;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).genericStaleComponentRemover(o0, arg1, o1);
        return;
    }

    /** allComponents()Ljava/util/Collection; */
    public static Object allComponents(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
                    o1 = ((api.java.util.LinkedHashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    o2 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o2).component;
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
                    o1 = ((api.java.util.LinkedHashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    o2 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o2).component;
                    ((api.java.util.List) o0).add(o2);
                    block = 4; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** allKeys()Ljava/util/Set; */
    public static Object allKeys(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashSet.$allocate();
        o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
        o1 = ((api.java.util.LinkedHashMap) o1).keySet();
        ((api.java.util.HashSet) o0).$init(o1);
        o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
        o1 = ((api.java.util.LinkedHashMap) o1).keySet();
        ((api.java.util.AbstractCollection) o0).addAll(o1);
        return o0;
    }

    /** endOfLife(Ljava/lang/String;)V */
    public static void endOfLife(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
                    o0 = ((api.java.util.AbstractMap) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
                    ((api.java.util.AbstractMap) o1).put(arg1, o0);
                    return;
            }
        }
    }

    /** find(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object find(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).getFromEitherMap(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    try {
                        arg1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) arg1).component;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getComponentCount()I */
    public static int getComponentCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
        i0 = ((api.java.util.AbstractMap) o0).size();
        o1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).lingerersMap;
        i1 = ((api.java.util.AbstractMap) o1).size();
        i0 = i0 + i1;
        return i0;
    }

    /** getMaxComponents()I */
    public static int getMaxComponents(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).maxComponents;
        return i0;
    }

    /** getOrCreate(Ljava/lang/String;J)Ljava/lang/Object; */
    public static Object getOrCreate(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).getFromEitherMap(arg1);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).buildComponent(arg1);
                        o1 = api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry.$allocate();
                        ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o1).$init(arg1, o0, arg2);
                        oA2 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).liveMap;
                        ((api.java.util.AbstractMap) oA2).put(arg1, o1);
                        o0 = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o0).setTimestamp(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker$Entry) o0).component;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTimeout()J */
    public static long getTimeout(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).timeout;
        return l0;
    }

    /** removeStaleComponents(J)V */
    public static void removeStaleComponents(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).isTooSoonForRemovalIteration(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).removeExcedentComponents();
                        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).removeStaleComponentsFromMainMap(arg1);
                        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).removeStaleComponentsFromLingerersMap(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setMaxComponents(I)V */
    public static void setMaxComponents(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).maxComponents = arg1;
        return;
    }

    /** setTimeout(J)V */
    public static void setTimeout(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).timeout = arg1;
        return;
    }
}
