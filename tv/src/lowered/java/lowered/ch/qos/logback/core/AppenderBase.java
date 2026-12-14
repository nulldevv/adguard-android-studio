package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.AppenderBase */
public abstract class AppenderBase {
    public static final int ALLOWED_REPEATS = 5;
    public int exceptionCount;
    /** Lch/qos/logback/core/spi/FilterAttachableImpl; */
    public Object fai;
    public boolean guard;
    public String name;
    public volatile boolean started;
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
        ((api.ch.qos.logback.core.AppenderBase) self).started = i0;
        ((api.ch.qos.logback.core.AppenderBase) self).guard = i0;
        o1 = api.ch.qos.logback.core.spi.FilterAttachableImpl.$allocate();
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o1).$init();
        ((api.ch.qos.logback.core.AppenderBase) self).fai = o1;
        ((api.ch.qos.logback.core.AppenderBase) self).statusRepeatCount = i0;
        ((api.ch.qos.logback.core.AppenderBase) self).exceptionCount = i0;
        return;
    }

    /** addFilter(Lch/qos/logback/core/filter/Filter;)V */
    public static void addFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AppenderBase) self).fai;
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).addFilter(arg1);
        return;
    }

    /** clearAllFilters()V */
    public static void clearAllFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AppenderBase) self).fai;
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).clearAllFilters();
        return;
    }

    /** doAppend(Ljava/lang/Object;)V */
    public static void doAppend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.ch.qos.logback.core.AppenderBase) self).guard;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    i0 = 5;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                case 5:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).guard = i1;
                        i1 = ((api.ch.qos.logback.core.AppenderBase) self).started;
                        if (i1 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.ch.qos.logback.core.AppenderBase) self).statusRepeatCount;
                        i1 = iA1 + 1;
                        ((api.ch.qos.logback.core.AppenderBase) self).statusRepeatCount = i1;
                        if (iA1 >= i0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Attempted to append to non started appender [";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        o3 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        o3 = "].";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.status.WarnStatus) arg1).$init(o1, self);
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = caughtError;
                    block = 25; continue;
                case 10:
                    arg1 = caughtError;
                    block = 21; continue;
                case 11:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).guard = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return;
                case 13:
                    arg1 = caughtError;
                    block = 26; continue;
                case 14:
                    try {
                        o1 = ((api.ch.qos.logback.core.AppenderBase) self).getFilterChainDecision(arg1);
                        o3 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    if (o1 != o3) { block = 18; continue; }
                case 16:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).guard = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    bridge.Runtime.unlock(self);
                    return;
                case 18:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).append(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).guard = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    block = 24; continue;
                case 21:
                    try {
                        i1 = ((api.ch.qos.logback.core.AppenderBase) self).exceptionCount;
                        i3 = i1 + 1;
                        ((api.ch.qos.logback.core.AppenderBase) self).exceptionCount = i3;
                        if (i1 >= i0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Appender [";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "] failed to append.";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    block = 19; continue;
                case 24:
                    bridge.Runtime.unlock(self);
                    return;
                case 25:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).guard = i2;
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 26:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCopyOfAttachedFiltersList()Ljava/util/List; */
    public static Object getCopyOfAttachedFiltersList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AppenderBase) self).fai;
        o0 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).getCopyOfAttachedFiltersList();
        return o0;
    }

    /** getFilterChainDecision(Ljava/lang/Object;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getFilterChainDecision(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AppenderBase) self).fai;
        arg1 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) o0).getFilterChainDecision(arg1);
        return arg1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AppenderBase) self).name;
        return o0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.AppenderBase) self).started;
        return i0;
    }

    /** setName(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.AppenderBase) self).name = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.ch.qos.logback.core.AppenderBase) self).started = i0;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.AppenderBase) self).started = i0;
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
        o1 = ((api.ch.qos.logback.core.AppenderBase) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
