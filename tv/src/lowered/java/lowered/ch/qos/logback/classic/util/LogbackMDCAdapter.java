package lowered.ch.qos.logback.classic.util;

/** ch.qos.logback.classic.util.LogbackMDCAdapter */
public final class LogbackMDCAdapter {
    public static final int MAP_COPY_OPERATION = 2;
    public static final int WRITE_OPERATION = 1;
    /** Ljava/lang/ThreadLocal; */
    public Object copyOnThreadLocal;
    /** Ljava/lang/ThreadLocal; */
    public Object lastOperation;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation = o0;
        return;
    }

    /** duplicateAndInsertNewMap(Ljava/util/Map;)Ljava/util/Map; */
    public static Object duplicateAndInsertNewMap(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o0 = api.java.util.Collections.synchronizedMap(o0);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(arg1);
                case 2:
                    try {
                        ((api.java.util.Map) o0).putAll(arg1);
                        bridge.Runtime.unlock(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) o0;
                case 5:
                    arg1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
                    ((api.java.lang.ThreadLocal) arg1).set(o0);
                    return o0;
            }
        }
    }

    /** getAndSetLastOperation(I)Ljava/lang/Integer; */
    public static Object getAndSetLastOperation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
        o1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.java.lang.ThreadLocal) o1).set(oA1);
        return o0;
    }

    /** wasLastOpReadOrNull(Ljava/lang/Integer;)Z */
    public static int wasLastOpReadOrNull(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation;
        i1 = 1;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.lang.ThreadLocal) o0).set(o1);
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
        ((api.java.lang.ThreadLocal) o0).remove();
        return;
    }

    /** get(Ljava/lang/String;)Ljava/lang/String; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCopyOfContextMap()Ljava/util/Map; */
    public static Object getCopyOfContextMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** getKeys()Ljava/util/Set; */
    public static Object getKeys(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).getPropertyMap();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o0).keySet();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getPropertyMap()Ljava/util/Map; */
    public static Object getPropertyMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation;
        i1 = 2;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.lang.ThreadLocal) o0).set(o1);
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** put(Ljava/lang/String;Ljava/lang/String;)V */
    public static void put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    i1 = 1;
                    o1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).getAndSetLastOperation(i1);
                    i1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).wasLastOpReadOrNull(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 6; continue;
                case 5:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).duplicateAndInsertNewMap(o0);
                    block = 4; continue;
                case 6:
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "key cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** remove(Ljava/lang/String;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = 1;
                    o1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).getAndSetLastOperation(i1);
                    i1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).wasLastOpReadOrNull(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).duplicateAndInsertNewMap(o0);
                case 6:
                    ((api.java.util.Map) o0).remove(arg1);
                    return;
            }
        }
    }

    /** setContextMap(Ljava/util/Map;)V */
    public static void setContextMap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).lastOperation;
        i1 = 1;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.lang.ThreadLocal) o0).set(o1);
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.java.util.Map) o0).putAll(arg1);
        arg1 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) self).copyOnThreadLocal;
        ((api.java.lang.ThreadLocal) arg1).set(o0);
        return;
    }
}
