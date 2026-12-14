package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.BasicStatusManager */
public final class BasicStatusManager {
    public static final int MAX_HEADER_COUNT = 150;
    public static final int TAIL_SIZE = 150;
    public int count;
    public int level;
    /** Ljava/util/List; */
    public Object statusList;
    /** Lch/qos/logback/core/spi/LogbackLock; */
    public Object statusListLock;
    /** Ljava/util/List; */
    public Object statusListenerList;
    /** Lch/qos/logback/core/spi/LogbackLock; */
    public Object statusListenerListLock;
    /** Lch/qos/logback/core/helpers/CyclicBuffer; */
    public Object tailBuffer;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.BasicStatusManager) self).count = i0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.ch.qos.logback.core.BasicStatusManager) self).statusList = o1;
        o1 = api.ch.qos.logback.core.helpers.CyclicBuffer.$allocate();
        i2 = 150;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) o1).$init(i2);
        ((api.ch.qos.logback.core.BasicStatusManager) self).tailBuffer = o1;
        o1 = api.ch.qos.logback.core.spi.LogbackLock.$allocate();
        ((api.ch.qos.logback.core.spi.LogbackLock) o1).$init();
        ((api.ch.qos.logback.core.BasicStatusManager) self).statusListLock = o1;
        ((api.ch.qos.logback.core.BasicStatusManager) self).level = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList = o0;
        o0 = api.ch.qos.logback.core.spi.LogbackLock.$allocate();
        ((api.ch.qos.logback.core.spi.LogbackLock) o0).$init();
        ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerListLock = o0;
        return;
    }

    /** checkForPresence(Ljava/util/List;Ljava/lang/Class;)Z */
    public static int checkForPresence(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.status.StatusListener.class);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    if (o0 != arg2) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** fireStatusAddEvent(Lch/qos/logback/core/status/Status;)V */
    public static void fireStatusAddEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerListLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList;
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.status.StatusListener.class);
                        ((api.ch.qos.logback.core.status.StatusListener) o2).addStatusEvent(arg1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** add(Lch/qos/logback/core/status/Status;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.BasicStatusManager) self).fireStatusAddEvent(arg1);
                    i0 = ((api.ch.qos.logback.core.BasicStatusManager) self).count;
                    i0 = i0 + 1;
                    ((api.ch.qos.logback.core.BasicStatusManager) self).count = i0;
                    i0 = ((api.ch.qos.logback.core.status.Status) arg1).getLevel();
                    i1 = ((api.ch.qos.logback.core.BasicStatusManager) self).level;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.status.Status) arg1).getLevel();
                    ((api.ch.qos.logback.core.BasicStatusManager) self).level = i0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListLock;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusList;
                        i1 = ((api.java.util.List) o1).size();
                        i2 = 150;
                        if (i1 >= i2) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusList;
                        ((api.java.util.List) o1).add(arg1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).tailBuffer;
                        ((api.ch.qos.logback.core.helpers.CyclicBuffer) o1).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** add(Lch/qos/logback/core/status/StatusListener;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerListLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = (arg1 instanceof api.ch.qos.logback.core.status.OnConsoleStatusListener ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList;
                        o2 = ((api.java.lang.Object) arg1).$getClass();
                        i1 = ((api.ch.qos.logback.core.BasicStatusManager) self).checkForPresence(o1, o2);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = 0;
                        arg1 = null;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList;
                        ((api.java.util.List) o1).add(arg1);
                        bridge.Runtime.unlock(o0);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addUniquely(Lch/qos/logback/core/status/StatusListener;Ljava/lang/Object;)Z */
    public static int addUniquely(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).getCopyOfStatusListenerList();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.status.StatusListener.class);
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    i2 = ((api.java.lang.Class) o2).isInstance(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "A previous listener of type [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "] has been already registered. Skipping double registration.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg1).$init(o0, arg2);
                    ((api.ch.qos.logback.core.BasicStatusManager) self).add(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    ((api.ch.qos.logback.core.BasicStatusManager) self).add$2(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListLock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.ch.qos.logback.core.BasicStatusManager) self).count = i1;
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusList;
                        ((api.java.util.List) o1).clear();
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).tailBuffer;
                        ((api.ch.qos.logback.core.helpers.CyclicBuffer) o1).clear();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getCopyOfStatusList()Ljava/util/List; */
    public static Object getCopyOfStatusList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusList;
                        ((api.java.util.ArrayList) o1).$init(o2);
                        o2 = ((api.ch.qos.logback.core.BasicStatusManager) self).tailBuffer;
                        o2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) o2).asList();
                        ((api.java.util.List) o1).addAll(o2);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getCopyOfStatusListenerList()Ljava/util/List; */
    public static Object getCopyOfStatusListenerList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerListLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList;
                        ((api.java.util.ArrayList) o1).$init(o2);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.BasicStatusManager) self).count;
        return i0;
    }

    /** getLevel()I */
    public static int getLevel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.BasicStatusManager) self).level;
        return i0;
    }

    /** remove(Lch/qos/logback/core/status/StatusListener;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerListLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.BasicStatusManager) self).statusListenerList;
                        ((api.java.util.List) o1).remove(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }
}
