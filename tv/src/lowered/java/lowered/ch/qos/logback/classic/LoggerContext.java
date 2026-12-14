package lowered.ch.qos.logback.classic;

/** ch.qos.logback.classic.LoggerContext */
public final class LoggerContext {
    public static boolean DEFAULT_PACKAGING_DATA;
    /** Ljava/util/List; */
    public Object frameworkPackages;
    /** Ljava/util/Map; */
    public Object loggerCache;
    /** Ljava/util/List; */
    public Object loggerContextListenerList;
    /** Lch/qos/logback/classic/spi/LoggerContextVO; */
    public Object loggerContextRemoteView;
    public int maxCallerDataDepth;
    public int noAppenderWarning;
    public boolean packagingDataEnabled;
    public int resetCount;
    /** Lch/qos/logback/classic/Logger; */
    public Object root;
    public int size;
    /** Lch/qos/logback/classic/spi/TurboFilterList; */
    public Object turboFilterList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        ((api.ch.qos.logback.core.ContextBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.LoggerContext) self).noAppenderWarning = i0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList = o1;
        o1 = api.ch.qos.logback.classic.spi.TurboFilterList.$allocate();
        ((api.ch.qos.logback.classic.spi.TurboFilterList) o1).$init();
        ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList = o1;
        ((api.ch.qos.logback.classic.LoggerContext) self).packagingDataEnabled = i0;
        i1 = 8;
        ((api.ch.qos.logback.classic.LoggerContext) self).maxCallerDataDepth = i1;
        ((api.ch.qos.logback.classic.LoggerContext) self).resetCount = i0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache = o0;
        o0 = api.ch.qos.logback.classic.spi.LoggerContextVO.$allocate();
        ((api.ch.qos.logback.classic.spi.LoggerContextVO) o0).$init(self);
        ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextRemoteView = o0;
        o0 = api.ch.qos.logback.classic.Logger.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "ROOT";
        ((api.ch.qos.logback.classic.Logger) o0).$init(o2, o1, self);
        ((api.ch.qos.logback.classic.LoggerContext) self).root = o0;
        o1 = api.ch.qos.logback.classic.Level.DEBUG;
        ((api.ch.qos.logback.classic.Logger) o0).setLevel(o1);
        o1 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache;
        ((api.java.util.Map) o1).put(o2, o0);
        ((api.ch.qos.logback.classic.LoggerContext) self).initEvaluatorMap();
        i0 = 1;
        ((api.ch.qos.logback.classic.LoggerContext) self).size = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.classic.LoggerContext) self).frameworkPackages = o0;
        return;
    }

    /** cancelScheduledTasks()V */
    public static void cancelScheduledTasks(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledFutures;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.concurrent.ScheduledFuture.class);
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.concurrent.Future) o1).cancel(i2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledFutures;
                    ((api.java.util.List) o0).clear();
                    return;
            }
        }
    }

    /** fireOnReset()V */
    public static void fireOnReset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                    ((api.ch.qos.logback.classic.spi.LoggerContextListener) o1).onReset(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** fireOnStart()V */
    public static void fireOnStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                    ((api.ch.qos.logback.classic.spi.LoggerContextListener) o1).onStart(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** fireOnStop()V */
    public static void fireOnStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                    ((api.ch.qos.logback.classic.spi.LoggerContextListener) o1).onStop(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** incSize()V */
    public static void incSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.LoggerContext) self).size;
        i0 = i0 + 1;
        ((api.ch.qos.logback.classic.LoggerContext) self).size = i0;
        return;
    }

    /** resetAllListeners()V */
    public static void resetAllListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** resetListenersExceptResetResistant()V */
    public static void resetListenersExceptResetResistant(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                    i3 = ((api.ch.qos.logback.classic.spi.LoggerContextListener) o2).isResetResistant();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 4:
                    o1 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    ((api.java.util.List) o1).retainAll(o0);
                    return;
            }
        }
    }

    /** resetStatusListeners()V */
    public static void resetStatusListeners(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).getStatusManager();
                    o1 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusListenerList();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.status.StatusListener.class);
                    ((api.ch.qos.logback.core.status.StatusManager) o0).remove(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** updateLoggerContextVO()V */
    public static void updateLoggerContextVO(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.spi.LoggerContextVO.$allocate();
        ((api.ch.qos.logback.classic.spi.LoggerContextVO) o0).$init(self);
        ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextRemoteView = o0;
        return;
    }

    /** addListener(Lch/qos/logback/classic/spi/LoggerContextListener;)V */
    public static void addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addTurboFilter(Lch/qos/logback/classic/turbo/TurboFilter;)V */
    public static void addTurboFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** exists(Ljava/lang/String;)Lch/qos/logback/classic/Logger; */
    public static Object exists(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.Logger.class);
        return arg1;
    }

    /** fireOnLevelChange(Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;)V */
    public static void fireOnLevelChange(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                    ((api.ch.qos.logback.classic.spi.LoggerContextListener) o1).onLevelChange(arg1, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getCopyOfListenerList()Ljava/util/List; */
    public static Object getCopyOfListenerList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** getFrameworkPackages()Ljava/util/List; */
    public static Object getFrameworkPackages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).frameworkPackages;
        return o0;
    }

    /** getLogger(Ljava/lang/Class;)Lch/qos/logback/classic/Logger; */
    public static Object getLogger(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getName();
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) self).getLogger(arg1);
        return arg1;
    }

    /** getLogger(Ljava/lang/String;)Lch/qos/logback/classic/Logger; */
    public static Object getLogger$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 18; continue; }
                case 1:
                    o0 = "ROOT";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.ch.qos.logback.classic.LoggerContext) self).root;
                    return arg1;
                case 3:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).root;
                    o1 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache;
                    o1 = ((api.java.util.Map) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.Logger.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 6:
                    i2 = api.ch.qos.logback.classic.util.LoggerNameUtil.getSeparatorIndexOf(arg1, i2);
                    i3 = -1;
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    o4 = arg1;
                    block = 9; continue;
                case 8:
                    o4 = ((api.java.lang.String) arg1).substring(i1, i2);
                case 9:
                    i5 = i2 + 1;
                    bridge.Runtime.lock(o0);
                case 10:
                    try {
                        o6 = ((api.ch.qos.logback.classic.Logger) o0).getChildByName(o4);
                        if (o6 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.ch.qos.logback.classic.Logger) o0).createChildByName(o4);
                        o7 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache;
                        ((api.java.util.Map) o7).put(o4, o6);
                        ((api.ch.qos.logback.classic.LoggerContext) self).incSize();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                        if (i2 != i3) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        return o6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i2 = i5;
                        o0 = o6;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "name argument cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getLogger(Ljava/lang/String;)Lr8/c; */
    public static Object getLogger$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) self).getLogger(arg1);
        return arg1;
    }

    /** getLoggerContextRemoteView()Lch/qos/logback/classic/spi/LoggerContextVO; */
    public static Object getLoggerContextRemoteView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextRemoteView;
        return o0;
    }

    /** getLoggerList()Ljava/util/List; */
    public static Object getLoggerList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerCache;
        o0 = ((api.java.util.Map) o0).values();
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init(o0);
        o0 = api.ch.qos.logback.classic.spi.LoggerComparator.$allocate();
        ((api.ch.qos.logback.classic.spi.LoggerComparator) o0).$init();
        api.java.util.Collections.sort(o1, o0);
        return o1;
    }

    /** getMaxCallerDataDepth()I */
    public static int getMaxCallerDataDepth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.LoggerContext) self).maxCallerDataDepth;
        return i0;
    }

    /** getTurboFilterChainDecision_0_3OrMore(Lr8/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getTurboFilterChainDecision_0_3OrMore(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    arg1 = ((api.ch.qos.logback.classic.spi.TurboFilterList) o0).getTurboFilterChainDecision(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** getTurboFilterChainDecision_1(Lr8/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getTurboFilterChainDecision_1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) arg5};
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o6 = arg6;
                    arg1 = ((api.ch.qos.logback.classic.spi.TurboFilterList) o0).getTurboFilterChainDecision(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** getTurboFilterChainDecision_2(Lr8/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getTurboFilterChainDecision_2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) arg5, (api.java.lang.Object) arg6};
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o6 = arg7;
                    arg1 = ((api.ch.qos.logback.classic.spi.TurboFilterList) o0).getTurboFilterChainDecision(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** getTurboFilterList()Lch/qos/logback/classic/spi/TurboFilterList; */
    public static Object getTurboFilterList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
        return o0;
    }

    /** initEvaluatorMap()V */
    public static void initEvaluatorMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = "EVALUATOR_MAP";
        ((api.ch.qos.logback.core.ContextBase) self).putObject(o1, o0);
        return;
    }

    /** isPackagingDataEnabled()Z */
    public static int isPackagingDataEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.LoggerContext) self).packagingDataEnabled;
        return i0;
    }

    /** noAppenderDefinedWarning(Lch/qos/logback/classic/Logger;)V */
    public static void noAppenderDefinedWarning(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.LoggerContext) self).noAppenderWarning;
                    i1 = i0 + 1;
                    ((api.ch.qos.logback.classic.LoggerContext) self).noAppenderWarning = i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).getStatusManager();
                    o1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No appenders present in context [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.core.ContextBase) self).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "] for logger [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.classic.Logger) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "].";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) o1).$init(o2, arg1);
                    ((api.ch.qos.logback.core.status.StatusManager) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** putProperties(Ljava/util/Properties;)V */
    public static void putProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Properties) arg1).stringPropertyNames();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.Properties) arg1).getProperty(o1);
                    ((api.ch.qos.logback.core.ContextBase) self).$parent$putProperty(o1, o2);
                    block = 1; continue;
                case 3:
                    ((api.ch.qos.logback.classic.LoggerContext) self).updateLoggerContextVO();
                    return;
            }
        }
    }

    /** putProperty(Ljava/lang/String;Ljava/lang/String;)V */
    public static void putProperty(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.ContextBase) self).$parent$putProperty(arg1, arg2);
        ((api.ch.qos.logback.classic.LoggerContext) self).updateLoggerContextVO();
        return;
    }

    /** removeListener(Lch/qos/logback/classic/spi/LoggerContextListener;)V */
    public static void removeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).loggerContextListenerList;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.LoggerContext) self).resetCount;
        i0 = i0 + 1;
        ((api.ch.qos.logback.classic.LoggerContext) self).resetCount = i0;
        ((api.ch.qos.logback.core.ContextBase) self).$parent$reset();
        ((api.ch.qos.logback.classic.LoggerContext) self).initEvaluatorMap();
        ((api.ch.qos.logback.core.ContextBase) self).initCollisionMaps();
        o0 = ((api.ch.qos.logback.classic.LoggerContext) self).root;
        ((api.ch.qos.logback.classic.Logger) o0).recursiveReset();
        ((api.ch.qos.logback.classic.LoggerContext) self).resetTurboFilterList();
        ((api.ch.qos.logback.classic.LoggerContext) self).cancelScheduledTasks();
        ((api.ch.qos.logback.classic.LoggerContext) self).fireOnReset();
        ((api.ch.qos.logback.classic.LoggerContext) self).resetListenersExceptResetResistant();
        ((api.ch.qos.logback.classic.LoggerContext) self).resetStatusListeners();
        return;
    }

    /** resetTurboFilterList()V */
    public static void resetTurboFilterList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.turbo.TurboFilter.class);
                    ((api.ch.qos.logback.classic.turbo.TurboFilter) o1).stop();
                    block = 1; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) self).turboFilterList;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).clear();
                    return;
            }
        }
    }

    /** setMaxCallerDataDepth(I)V */
    public static void setMaxCallerDataDepth(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.LoggerContext) self).maxCallerDataDepth = arg1;
        return;
    }

    /** setName(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.ContextBase) self).$parent$setName(arg1);
        ((api.ch.qos.logback.classic.LoggerContext) self).updateLoggerContextVO();
        return;
    }

    /** setPackagingDataEnabled(Z)V */
    public static void setPackagingDataEnabled(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.LoggerContext) self).packagingDataEnabled = arg1;
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.LoggerContext) self).size;
        return i0;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        ((api.ch.qos.logback.core.ContextBase) self).$parent$start();
        ((api.ch.qos.logback.classic.LoggerContext) self).fireOnStart();
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        ((api.ch.qos.logback.classic.LoggerContext) self).reset();
        ((api.ch.qos.logback.classic.LoggerContext) self).fireOnStop();
        ((api.ch.qos.logback.classic.LoggerContext) self).resetAllListeners();
        ((api.ch.qos.logback.core.ContextBase) self).$parent$stop();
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
        o1 = ((api.ch.qos.logback.core.ContextBase) self).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
