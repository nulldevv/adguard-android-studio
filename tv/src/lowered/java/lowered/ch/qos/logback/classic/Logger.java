package lowered.ch.qos.logback.classic;

/** ch.qos.logback.classic.Logger */
public final class Logger {
    public static final String FQCN = "ch.qos.logback.classic.Logger";
    public static final long serialVersionUID = 5454405123156820674L;
    /** Lch/qos/logback/core/spi/AppenderAttachableImpl; */
    public transient Object aai;
    public transient boolean additive;
    /** Ljava/util/List; */
    public transient Object childrenList;
    public transient int effectiveLevelInt;
    /** Lch/qos/logback/classic/Level; */
    public transient Object level;
    /** Lch/qos/logback/classic/LoggerContext; */
    public transient Object loggerContext;
    public String name;
    /** Lch/qos/logback/classic/Logger; */
    public transient Object parent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/LoggerContext;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.ch.qos.logback.classic.Logger) self).additive = i0;
        ((api.ch.qos.logback.classic.Logger) self).name = arg1;
        ((api.ch.qos.logback.classic.Logger) self).parent = arg2;
        ((api.ch.qos.logback.classic.Logger) self).loggerContext = arg3;
        return;
    }

    /** appendLoopOnAppenders(Lch/qos/logback/classic/spi/ILoggingEvent;)I */
    public static int appendLoopOnAppenders(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).appendLoopOnAppenders(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** buildLoggingEventAndAppend(Ljava/lang/String;Lr8/f;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void buildLoggingEventAndAppend(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o7 = api.ch.qos.logback.classic.spi.LoggingEvent.$allocate();
        o0 = o7;
        o1 = arg1;
        o2 = self;
        o3 = arg3;
        o4 = arg4;
        o5 = arg6;
        o6 = arg5;
        ((api.ch.qos.logback.classic.spi.LoggingEvent) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.ch.qos.logback.classic.spi.LoggingEvent) o7).setMarker(arg2);
        ((api.ch.qos.logback.classic.Logger) self).callAppenders(o7);
        return;
    }

    /** callTurboFilters(Lr8/f;Lch/qos/logback/classic/Level;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object callTurboFilters(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        o2 = self;
        o3 = arg2;
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) o0).getTurboFilterChainDecision_0_3OrMore(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** filterAndLog_0_Or3Plus(Ljava/lang/String;Lr8/f;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void filterAndLog_0_Or3Plus(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    o1 = arg2;
                    o2 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) o0).getTurboFilterChainDecision_0_3OrMore(o1, o2, o3, o4, o5, o6);
                    o1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i1 = ((api.ch.qos.logback.classic.Level) arg3).levelInt;
                    if (i0 <= i1) { block = 5; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.ch.qos.logback.classic.Logger) self).buildLoggingEventAndAppend(arg1, arg2, arg3, arg4, arg5, arg6);
                    return;
            }
        }
    }

    /** filterAndLog_1(Ljava/lang/String;Lr8/f;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void filterAndLog_1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    o1 = arg2;
                    o2 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) o0).getTurboFilterChainDecision_1(o1, o2, o3, o4, o5, o6);
                    o1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i1 = ((api.ch.qos.logback.classic.Level) arg3).levelInt;
                    if (i0 <= i1) { block = 5; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) arg5};
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o8 = arg6;
                    ((api.ch.qos.logback.classic.Logger) o2).buildLoggingEventAndAppend(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** filterAndLog_2(Ljava/lang/String;Lr8/f;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void filterAndLog_2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o0 = ((api.ch.qos.logback.classic.Logger) o8).loggerContext;
                    o1 = arg2;
                    o2 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) o0).getTurboFilterChainDecision_2(o1, o2, o3, o4, o5, o6, o7);
                    o1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.classic.Logger) o8).effectiveLevelInt;
                    o3 = arg3;
                    i1 = ((api.ch.qos.logback.classic.Level) o3).levelInt;
                    if (i0 <= i1) { block = 5; continue; }
                case 2:
                    return;
                case 3:
                    o3 = arg3;
                    o1 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) arg5, (api.java.lang.Object) arg6};
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o6 = arg7;
                    ((api.ch.qos.logback.classic.Logger) o0).buildLoggingEventAndAppend(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** handleParentLevelChange(I)V */
    public static void handleParentLevelChange(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).level;
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt = arg1;
                        o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.java.util.List) o0).size();
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        if (i1 >= i0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                        o2 = ((api.java.util.List) o2).get(i1);
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.Logger.class);
                        ((api.ch.qos.logback.classic.Logger) o2).handleParentLevelChange(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 7:
                    oA1 = caughtError;
                    block = 9; continue;
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** isRootLogger()Z */
    public static int isRootLogger(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).parent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** localLevelReset()V */
    public static void localLevelReset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10000;
                    ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt = i0;
                    i0 = ((api.ch.qos.logback.classic.Logger) self).isRootLogger();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.ch.qos.logback.classic.Level.DEBUG;
                case 2:
                    ((api.ch.qos.logback.classic.Logger) self).level = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** addAppender(Lch/qos/logback/core/Appender;)V */
    public static void addAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.spi.AppenderAttachableImpl.$allocate();
                        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).$init();
                        ((api.ch.qos.logback.classic.Logger) self).aai = o0;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).addAppender(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** callAppenders(Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void callAppenders(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = self;
                case 1:
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    i2 = ((api.ch.qos.logback.classic.Logger) o1).appendLoopOnAppenders(arg1);
                    i0 = i0 + i2;
                    i2 = ((api.ch.qos.logback.classic.Logger) o1).additive;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.ch.qos.logback.classic.Logger) o1).parent;
                    block = 1; continue;
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    ((api.ch.qos.logback.classic.LoggerContext) arg1).noAppenderDefinedWarning(self);
                case 7:
                    return;
            }
        }
    }

    /** createChildByLastNamePart(Ljava/lang/String;)Lch/qos/logback/classic/Logger; */
    public static Object createChildByLastNamePart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.classic.util.LoggerNameUtil.getFirstSeparatorIndexOf(arg1);
                    i1 = -1;
                    i2 = 46;
                    if (i0 != i1) { block = 7; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.Logger) self).childrenList = o0;
                case 3:
                    i0 = ((api.ch.qos.logback.classic.Logger) self).isRootLogger();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.ch.qos.logback.classic.Logger.$allocate();
                    o1 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    ((api.ch.qos.logback.classic.Logger) o0).$init(arg1, self, o1);
                    block = 6; continue;
                case 5:
                    o0 = api.ch.qos.logback.classic.Logger.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = ((api.ch.qos.logback.classic.Logger) self).name;
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    ((api.ch.qos.logback.classic.Logger) o0).$init(arg1, self, o1);
                case 6:
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    ((api.java.util.List) arg1).add(o0);
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    ((api.ch.qos.logback.classic.Logger) o0).effectiveLevelInt = iA1;
                    return o0;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Child name [";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " passed as parameter, may not include [";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** createChildByName(Ljava/lang/String;)Lch/qos/logback/classic/Logger; */
    public static Object createChildByName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).name;
                    i0 = ((api.java.lang.String) o0).length();
                    i0 = i0 + 1;
                    i0 = api.ch.qos.logback.classic.util.LoggerNameUtil.getSeparatorIndexOf(arg1, i0);
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.Logger) self).childrenList = o0;
                case 3:
                    o0 = api.ch.qos.logback.classic.Logger.$allocate();
                    o1 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                    ((api.ch.qos.logback.classic.Logger) o0).$init(arg1, self, o1);
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    ((api.java.util.List) arg1).add(o0);
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    ((api.ch.qos.logback.classic.Logger) o0).effectiveLevelInt = iA1;
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "For logger [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.classic.Logger) self).name;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "] child name [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " passed as parameter, may not include \'.\' after index";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).name;
                    iA1 = ((api.java.lang.String) arg1).length();
                    iA1 = iA1 + 1;
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** debug(Ljava/lang/String;)V */
    public static void debug(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void debug$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void debug$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void debug$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o6 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void debug$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Lr8/f;Ljava/lang/String;)V */
    public static void debug$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Lr8/f;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void debug$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Lr8/f;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void debug$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i7 = 0;
        o7 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** debug(Lr8/f;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void debug$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** debug(Lr8/f;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void debug$10(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.DEBUG;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** detachAndStopAllAppenders()V */
    public static void detachAndStopAllAppenders(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAndStopAllAppenders();
                case 2:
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
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAppender(arg1);
                    return iA1;
            }
        }
    }

    /** detachAppender(Ljava/lang/String;)Z */
    public static int detachAppender$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAppender$2(arg1);
                    return iA1;
            }
        }
    }

    /** error(Ljava/lang/String;)V */
    public static void error(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void error$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void error$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void error$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o6 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void error$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Lr8/f;Ljava/lang/String;)V */
    public static void error$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Lr8/f;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void error$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Lr8/f;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void error$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i7 = 0;
        o7 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** error(Lr8/f;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void error$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** error(Lr8/f;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void error$10(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.ERROR;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** getAppender(Ljava/lang/String;)Lch/qos/logback/core/Appender; */
    public static Object getAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).getAppender(arg1);
                    return arg1;
            }
        }
    }

    /** getChildByName(Ljava/lang/String;)Lch/qos/logback/classic/Logger; */
    public static Object getChildByName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.classic.Logger.class);
                    o4 = ((api.ch.qos.logback.classic.Logger) o3).getName();
                    i4 = ((api.java.lang.String) arg1).$equals(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** getEffectiveLevel()Lch/qos/logback/classic/Level; */
    public static Object getEffectiveLevel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
        o0 = api.ch.qos.logback.classic.Level.toLevel(i0);
        return o0;
    }

    /** getEffectiveLevelInt()I */
    public static int getEffectiveLevelInt(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
        return i0;
    }

    /** getLevel()Lch/qos/logback/classic/Level; */
    public static Object getLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.Logger) self).level;
        return o0;
    }

    /** getLoggerContext()Lch/qos/logback/classic/LoggerContext; */
    public static Object getLoggerContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.Logger) self).name;
        return o0;
    }

    /** info(Ljava/lang/String;)V */
    public static void info(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void info$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void info$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** info(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void info$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o6 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void info$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Lr8/f;Ljava/lang/String;)V */
    public static void info$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Lr8/f;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void info$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Lr8/f;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void info$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i7 = 0;
        o7 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** info(Lr8/f;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void info$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** info(Lr8/f;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void info$10(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.INFO;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** isAdditive()Z */
    public static int isAdditive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.Logger) self).additive;
        return i0;
    }

    /** isAttached(Lch/qos/logback/core/Appender;)Z */
    public static int isAttached(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).isAttached(arg1);
                    return iA1;
            }
        }
    }

    /** isDebugEnabled()Z */
    public static int isDebugEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.ch.qos.logback.classic.Logger) self).isDebugEnabled(o0);
        return i0;
    }

    /** isDebugEnabled(Lr8/f;)Z */
    public static int isDebugEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.Level.DEBUG;
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, o0);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i0 = 10000;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isEnabledFor(Lch/qos/logback/classic/Level;)Z */
    public static int isEnabledFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.ch.qos.logback.classic.Logger) self).isEnabledFor(o0, arg1);
        return iA1;
    }

    /** isEnabledFor(Lr8/f;Lch/qos/logback/classic/Level;)Z */
    public static int isEnabledFor$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, arg2);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    iA2 = ((api.ch.qos.logback.classic.Level) arg2).levelInt;
                    if (iA1 > iA2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    arg2 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg2 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != arg2) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** isErrorEnabled()Z */
    public static int isErrorEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.ch.qos.logback.classic.Logger) self).isErrorEnabled(o0);
        return i0;
    }

    /** isErrorEnabled(Lr8/f;)Z */
    public static int isErrorEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.Level.ERROR;
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, o0);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i0 = 40000;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isInfoEnabled()Z */
    public static int isInfoEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.ch.qos.logback.classic.Logger) self).isInfoEnabled(o0);
        return i0;
    }

    /** isInfoEnabled(Lr8/f;)Z */
    public static int isInfoEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.Level.INFO;
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, o0);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i0 = 20000;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isTraceEnabled()Z */
    public static int isTraceEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.ch.qos.logback.classic.Logger) self).isTraceEnabled(o0);
        return i0;
    }

    /** isTraceEnabled(Lr8/f;)Z */
    public static int isTraceEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.Level.TRACE;
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, o0);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i0 = 5000;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isWarnEnabled()Z */
    public static int isWarnEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.ch.qos.logback.classic.Logger) self).isWarnEnabled(o0);
        return i0;
    }

    /** isWarnEnabled(Lr8/f;)Z */
    public static int isWarnEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.Level.WARN;
                    arg1 = ((api.ch.qos.logback.classic.Logger) self).callTurboFilters(arg1, o0);
                    o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                    i0 = 30000;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown FilterReply value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** iteratorForAppenders()Ljava/util/Iterator; */
    public static Object iteratorForAppenders(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.Logger) self).aai;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.EMPTY_LIST;
                    o0 = ((api.java.util.List) o0).iterator();
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).iteratorForAppenders();
                    return o0;
            }
        }
    }

    /** log(Lr8/f;Ljava/lang/String;ILjava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void log(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o3 = api.ch.qos.logback.classic.Level.fromLocationAwareLoggerInteger(arg3);
        o0 = self;
        o1 = arg2;
        o2 = arg1;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** log(Ls8/c;)V */
    public static void log$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        o0 = ((api.s8.LoggingEvent) arg1).getLevel();
        i0 = ((api.s8.Level) o0).toInt();
        o4 = api.ch.qos.logback.classic.Level.fromLocationAwareLoggerInteger(i0);
        o2 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = ((api.s8.LoggingEvent) arg1).getMarker();
        o5 = ((api.s8.LoggingEvent) arg1).getMessage();
        o6 = ((api.s8.LoggingEvent) arg1).getArgumentArray();
        o7 = ((api.s8.LoggingEvent) arg1).getThrowable();
        o1 = self;
        ((api.ch.qos.logback.classic.Logger) o1).filterAndLog_0_Or3Plus(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.Logger) self).getName();
        o0 = api.r8.LoggerFactory.j(o0);
        return o0;
    }

    /** recursiveReset()V */
    public static void recursiveReset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.classic.Logger) self).detachAndStopAllAppenders();
                    ((api.ch.qos.logback.classic.Logger) self).localLevelReset();
                    i0 = 1;
                    ((api.ch.qos.logback.classic.Logger) self).additive = i0;
                    o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    o1 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init(o1);
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.Logger.class);
                    ((api.ch.qos.logback.classic.Logger) o1).recursiveReset();
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** setAdditive(Z)V */
    public static void setAdditive(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.Logger) self).additive = arg1;
        return;
    }

    /** setLevel(Lch/qos/logback/classic/Level;)V */
    public static void setLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).level;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    if (arg1 != null) { block = 9; continue; }
                case 5:
                    try {
                        i0 = ((api.ch.qos.logback.classic.Logger) self).isRootLogger();
                        if (i0 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "The level of the root logger cannot be set to null";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.ch.qos.logback.classic.Logger) self).level = arg1;
                        if (arg1 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.ch.qos.logback.classic.Logger) self).parent;
                        i0 = ((api.ch.qos.logback.classic.Logger) arg1).effectiveLevelInt;
                        ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt = i0;
                        arg1 = ((api.ch.qos.logback.classic.Logger) arg1).getEffectiveLevel();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i0 = ((api.ch.qos.logback.classic.Level) arg1).levelInt;
                        ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                        if (o0 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i0 = ((api.java.util.List) o0).size();
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        if (i1 >= i0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.ch.qos.logback.classic.Logger) self).childrenList;
                        o2 = ((api.java.util.List) o2).get(i1);
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.Logger.class);
                        i3 = ((api.ch.qos.logback.classic.Logger) self).effectiveLevelInt;
                        ((api.ch.qos.logback.classic.Logger) o2).handleParentLevelChange(i3);
                        i1 = i1 + 1;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o0 = ((api.ch.qos.logback.classic.Logger) self).loggerContext;
                        ((api.ch.qos.logback.classic.LoggerContext) o0).fireOnLevelChange(self, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    bridge.Runtime.unlock(self);
                    return;
                case 18:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Logger[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.classic.Logger) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** trace(Ljava/lang/String;)V */
    public static void trace(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void trace$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void trace$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** trace(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void trace$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o6 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void trace$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Lr8/f;Ljava/lang/String;)V */
    public static void trace$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Lr8/f;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void trace$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Lr8/f;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void trace$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i7 = 0;
        o7 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** trace(Lr8/f;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void trace$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** trace(Lr8/f;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void trace$10(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.TRACE;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Ljava/lang/String;)V */
    public static void warn(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void warn$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void warn$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** warn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void warn$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o6 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void warn$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        o5 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Lr8/f;Ljava/lang/String;)V */
    public static void warn$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Lr8/f;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void warn$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_1(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Lr8/f;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void warn$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i7 = 0;
        o7 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_2(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** warn(Lr8/f;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void warn$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** warn(Lr8/f;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void warn$10(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o1 = api.ch.qos.logback.classic.Logger.FQCN;
        o3 = api.ch.qos.logback.classic.Level.WARN;
        i6 = 0;
        o6 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.ch.qos.logback.classic.Logger) o0).filterAndLog_0_Or3Plus(o1, o2, o3, o4, o5, o6);
        return;
    }
}
