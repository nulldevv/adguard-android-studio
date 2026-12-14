package lowered.ch.qos.logback.core.spi;

/** ch.qos.logback.core.spi.AppenderAttachableImpl */
public final class AppenderAttachableImpl {
    public static long START;
    /** Lch/qos/logback/core/util/COWArrayList; */
    public Object appenderList;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        api.ch.qos.logback.core.spi.AppenderAttachableImpl.START = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.ch.qos.logback.core.util.COWArrayList.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new api.ch.qos.logback.core.Appender[i1];
        ((api.ch.qos.logback.core.util.COWArrayList) o0).$init(o1);
        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList = o0;
        return;
    }

    /** addAppender(Lch/qos/logback/core/Appender;)V */
    public static void addAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    ((api.ch.qos.logback.core.util.COWArrayList) o0).addIfAbsent(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Null argument disallowed";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** appendLoopOnAppenders(Ljava/lang/Object;)I */
    public static int appendLoopOnAppenders(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    o0 = ((api.ch.qos.logback.core.util.COWArrayList) o0).asTypedArray();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.Appender[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    ((api.ch.qos.logback.core.Appender) o4).doAppend(arg1);
                    i3 = i3 + 1;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return i3;
            }
        }
    }

    /** detachAndStopAllAppenders()V */
    public static void detachAndStopAllAppenders(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    o0 = ((api.ch.qos.logback.core.util.COWArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.Appender.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) o1).stop();
                    block = 1; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    ((api.ch.qos.logback.core.util.COWArrayList) o0).clear();
                    return;
            }
        }
    }

    /** detachAppender(Lch/qos/logback/core/Appender;)Z */
    public static int detachAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    iA1 = ((api.ch.qos.logback.core.util.COWArrayList) o0).remove(arg1);
                    return iA1;
            }
        }
    }

    /** detachAppender(Ljava/lang/String;)Z */
    public static int detachAppender$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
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
                    o1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    o1 = ((api.ch.qos.logback.core.util.COWArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.Appender.class);
                    o3 = ((api.ch.qos.logback.core.Appender) o2).getName();
                    i3 = ((api.java.lang.String) arg1).$equals(o3);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    arg1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    i0 = ((api.ch.qos.logback.core.util.COWArrayList) arg1).remove(o2);
                case 6:
                    return i0;
            }
        }
    }

    /** getAppender(Ljava/lang/String;)Lch/qos/logback/core/Appender; */
    public static Object getAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    o1 = ((api.ch.qos.logback.core.util.COWArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.Appender.class);
                    o3 = ((api.ch.qos.logback.core.Appender) o2).getName();
                    i3 = ((api.java.lang.String) arg1).$equals(o3);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    return o2;
                case 6:
                    return o0;
            }
        }
    }

    /** isAttached(Lch/qos/logback/core/Appender;)Z */
    public static int isAttached(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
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
                    o1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
                    o1 = ((api.ch.qos.logback.core.util.COWArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.Appender.class);
                    if (o2 != arg1) { block = 3; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** iteratorForAppenders()Ljava/util/Iterator; */
    public static Object iteratorForAppenders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) self).appenderList;
        o0 = ((api.ch.qos.logback.core.util.COWArrayList) o0).iterator();
        return o0;
    }
}
