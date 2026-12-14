package lowered.ch.qos.logback.core.status;

/** ch.qos.logback.core.status.StatusBase */
public final class StatusBase {
    /** Ljava/util/List; */
    public static Object EMPTY_LIST;
    /** Ljava/util/List; */
    public Object childrenList;
    public long date;
    public int level;
    public String message;
    /** Ljava/lang/Object; */
    public Object origin;
    /** Ljava/lang/Throwable; */
    public Object throwable;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).$init(i1);
        api.ch.qos.logback.core.status.StatusBase.EMPTY_LIST = o0;
        return;
    }

    /** <init>(ILjava/lang/String;Ljava/lang/Object;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.status.StatusBase) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(ILjava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        long lA1 = 0L;
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.status.StatusBase) self).level = arg1;
        ((api.ch.qos.logback.core.status.StatusBase) self).message = arg2;
        ((api.ch.qos.logback.core.status.StatusBase) self).origin = arg3;
        ((api.ch.qos.logback.core.status.StatusBase) self).throwable = arg4;
        lA1 = api.java.lang.System.currentTimeMillis();
        ((api.ch.qos.logback.core.status.StatusBase) self).date = lA1;
        return;
    }

    /** add(Lch/qos/logback/core/status/Status;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).childrenList;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        ((api.ch.qos.logback.core.status.StatusBase) self).childrenList = o0;
                        block = 4; continue;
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
                        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).childrenList;
                        ((api.java.util.List) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    try {
                        arg1 = api.java.lang.NullPointerException.$allocate();
                        o0 = "Null values are not valid Status.";
                        ((api.java.lang.NullPointerException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.status.StatusBase.class);
                    i2 = ((api.ch.qos.logback.core.status.StatusBase) self).level;
                    i3 = ((api.ch.qos.logback.core.status.StatusBase) arg1).level;
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o2 = ((api.ch.qos.logback.core.status.StatusBase) self).message;
                    arg1 = ((api.ch.qos.logback.core.status.StatusBase) arg1).message;
                    if (o2 != null) { block = 11; continue; }
                case 9:
                    if (arg1 == null) { block = 13; continue; }
                case 10:
                    return i1;
                case 11:
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    return i0;
            }
        }
    }

    /** getDate()Ljava/lang/Long; */
    public static Object getDate(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.core.status.StatusBase) self).date;
        o0 = api.java.lang.Long.valueOf(l0);
        return o0;
    }

    /** getEffectiveLevel()I */
    public static int getEffectiveLevel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.ch.qos.logback.core.status.StatusBase) self).level;
                        o1 = ((api.ch.qos.logback.core.status.StatusBase) self).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.status.Status.class);
                        i2 = ((api.ch.qos.logback.core.status.Status) o2).getEffectiveLevel();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i2 <= i0) { block = 2; continue; }
                case 5:
                    i0 = i2;
                    block = 2; continue;
                case 6:
                    o0 = caughtError;
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getLevel()I */
    public static int getLevel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.status.StatusBase) self).level;
        return i0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).message;
        return o0;
    }

    /** getOrigin()Ljava/lang/Object; */
    public static Object getOrigin(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).origin;
        return o0;
    }

    /** getThrowable()Ljava/lang/Throwable; */
    public static Object getThrowable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).throwable;
        return o0;
    }

    /** hasChildren()Z */
    public static int hasChildren(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).childrenList;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.util.List) o0).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i0 <= 0) { block = 6; continue; }
                case 4:
                    i0 = 1;
                    block = 7; continue;
                case 5:
                    o0 = caughtError;
                    block = 8; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.status.StatusBase) self).level;
                    i1 = 31;
                    i0 = i0 + i1;
                    i0 = i0 * i1;
                    o1 = ((api.ch.qos.logback.core.status.StatusBase) self).message;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).childrenList;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    o0 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o0 = api.ch.qos.logback.core.status.StatusBase.EMPTY_LIST;
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** remove(Lch/qos/logback/core/status/Status;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.status.StatusBase) self).childrenList;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    try {
                        iA1 = ((api.java.util.List) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.ch.qos.logback.core.status.StatusBase) self).getEffectiveLevel();
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 2:
                    i2 = 2;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o1 = "ERROR";
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 8; continue;
                case 6:
                    o1 = "WARN";
                    block = 5; continue;
                case 7:
                    o1 = "INFO";
                    block = 5; continue;
                case 8:
                    o1 = ((api.ch.qos.logback.core.status.StatusBase) self).origin;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o1 = " in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.status.StatusBase) self).origin;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " -";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 10:
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = ((api.ch.qos.logback.core.status.StatusBase) self).message;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.status.StatusBase) self).throwable;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.status.StatusBase) self).throwable;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 12:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
