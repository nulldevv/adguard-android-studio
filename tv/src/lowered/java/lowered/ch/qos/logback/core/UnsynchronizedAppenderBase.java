package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.UnsynchronizedAppenderBase */
public abstract class UnsynchronizedAppenderBase {
    public static final int ALLOWED_REPEATS = 3;
    public int exceptionCount;
    /** Lch/qos/logback/core/spi/FilterAttachableImpl; */
    public Object fai;
    /** Ljava/lang/ThreadLocal; */
    public Object guard;
    public String name;
    public boolean started;
    public int statusRepeatCount;

    /** append(Ljava/lang/Object;)V */
    public abstract void append(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
        o1 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o1).$init();
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard = o1;
        o1 = api.ch.qos.logback.core.spi.FilterAttachableImpl.$allocate();
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o1).$init();
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).fai = o1;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).statusRepeatCount = i0;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).exceptionCount = i0;
        return;
    }

    /** addFilter(Lch/qos/logback/core/filter/Filter;)V */
    public static void addFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).fai;
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).addFilter(arg1);
        return;
    }

    /** clearAllFilters()V */
    public static void clearAllFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).fai;
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).clearAllFilters();
        return;
    }

    /** doAppend(Ljava/lang/Object;)V */
    public static void doAppend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Boolean.TRUE;
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard;
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    i1 = ((api.java.lang.Boolean) o0).$equals(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 3;
                case 3:
                    try {
                        o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard;
                        ((api.java.lang.ThreadLocal) o2).set(o0);
                        i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started;
                        if (i0 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).statusRepeatCount;
                        i0 = iA1 + 1;
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).statusRepeatCount = i0;
                        if (iA1 >= i1) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o2 = "Attempted to append to non started appender [";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o2 = "].";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.ch.qos.logback.core.status.WarnStatus) arg1).$init(o0, self);
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    block = 18; continue;
                case 8:
                    arg1 = caughtError;
                    block = 14; continue;
                case 9:
                    arg1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard;
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.java.lang.ThreadLocal) arg1).set(o0);
                    return;
                case 10:
                    try {
                        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getFilterChainDecision(arg1);
                        o2 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                        if (o0 != o2) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).append(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    arg1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard;
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.java.lang.ThreadLocal) arg1).set(o0);
                    block = 17; continue;
                case 14:
                    try {
                        i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).exceptionCount;
                        i2 = i0 + 1;
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).exceptionCount = i2;
                        if (i0 >= i1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Appender [";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "] failed to append.";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    block = 13; continue;
                case 17:
                    return;
                case 18:
                    o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).guard;
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCopyOfAttachedFiltersList()Ljava/util/List; */
    public static Object getCopyOfAttachedFiltersList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).fai;
        o0 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).getCopyOfAttachedFiltersList();
        return o0;
    }

    /** getFilterChainDecision(Ljava/lang/Object;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getFilterChainDecision(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).fai;
        arg1 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).getFilterChainDecision(arg1);
        return arg1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
        return o0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started;
        return i0;
    }

    /** setName(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
