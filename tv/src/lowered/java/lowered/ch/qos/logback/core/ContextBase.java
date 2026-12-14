package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.ContextBase */
public final class ContextBase {
    public long birthTime;
    /** Lch/qos/logback/core/spi/LogbackLock; */
    public Object configurationLock;
    /** Lch/qos/logback/core/LifeCycleManager; */
    public Object lifeCycleManager;
    public String name;
    /** Ljava/util/Map; */
    public Object objectMap;
    /** Ljava/util/Map; */
    public Object propertyMap;
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public Object scheduledExecutorService;
    /** Ljava/util/List; */
    public Object scheduledFutures;
    /** Lch/qos/logback/core/status/StatusManager; */
    public Object sm;
    public boolean started;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.ch.qos.logback.core.ContextBase) self).birthTime = l0;
        o0 = api.ch.qos.logback.core.BasicStatusManager.$allocate();
        ((api.ch.qos.logback.core.BasicStatusManager) o0).$init();
        ((api.ch.qos.logback.core.ContextBase) self).sm = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.core.ContextBase) self).propertyMap = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.core.ContextBase) self).objectMap = o0;
        o0 = api.ch.qos.logback.core.spi.LogbackLock.$allocate();
        ((api.ch.qos.logback.core.spi.LogbackLock) o0).$init();
        ((api.ch.qos.logback.core.ContextBase) self).configurationLock = o0;
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.ch.qos.logback.core.ContextBase) self).scheduledFutures = o0;
        ((api.ch.qos.logback.core.ContextBase) self).initCollisionMaps();
        return;
    }

    /** removeShutdownHook()V */
    public static void removeShutdownHook(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SHUTDOWN_HOOK";
                    o1 = ((api.ch.qos.logback.core.ContextBase) self).getObject(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Thread.class);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    ((api.ch.qos.logback.core.ContextBase) self).removeObject(o0);
                case 2:
                    try {
                        o0 = api.java.lang.Runtime.getRuntime();
                        ((api.java.lang.Runtime) o0).removeShutdownHook(o1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** stopExecutorService()V */
    public static void stopExecutorService(Object self) throws Throwable {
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
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledExecutorService;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.ch.qos.logback.core.util.ExecutorServiceUtil.shutdown(o0);
                        i0 = 0;
                        o0 = null;
                        ((api.ch.qos.logback.core.ContextBase) self).scheduledExecutorService = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** addScheduledFuture(Ljava/util/concurrent/ScheduledFuture;)V */
    public static void addScheduledFuture(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledFutures;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** getBirthTime()J */
    public static long getBirthTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.core.ContextBase) self).birthTime;
        return l0;
    }

    /** getConfigurationLock()Ljava/lang/Object; */
    public static Object getConfigurationLock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).configurationLock;
        return o0;
    }

    /** getCopyOfPropertyMap()Ljava/util/Map; */
    public static Object getCopyOfPropertyMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashMap.$allocate();
        o1 = ((api.ch.qos.logback.core.ContextBase) self).propertyMap;
        ((api.java.util.HashMap) o0).$init(o1);
        return o0;
    }

    /** getExecutorService()Ljava/util/concurrent/ExecutorService; */
    public static Object getExecutorService(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).getScheduledExecutorService();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getLifeCycleManager()Lch/qos/logback/core/LifeCycleManager; */
    public static Object getLifeCycleManager(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).lifeCycleManager;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.LifeCycleManager.$allocate();
                        ((api.ch.qos.logback.core.LifeCycleManager) o0).$init();
                        ((api.ch.qos.logback.core.ContextBase) self).lifeCycleManager = o0;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).lifeCycleManager;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).name;
        return o0;
    }

    /** getObject(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).objectMap;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        return arg1;
    }

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "CONTEXT_NAME";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.ContextBase) self).getName();
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).propertyMap;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
            }
        }
    }

    /** getScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object getScheduledExecutorService(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledExecutorService;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.util.ExecutorServiceUtil.newScheduledExecutorService();
                        ((api.ch.qos.logback.core.ContextBase) self).scheduledExecutorService = o0;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.ContextBase) self).scheduledExecutorService;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getScheduledFutures()Ljava/util/List; */
    public static Object getScheduledFutures(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.core.ContextBase) self).scheduledFutures;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** getStatusManager()Lch/qos/logback/core/status/StatusManager; */
    public static Object getStatusManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).sm;
        return o0;
    }

    /** initCollisionMaps()V */
    public static void initCollisionMaps(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = "FA_FILENAME_COLLISION_MAP";
        ((api.ch.qos.logback.core.ContextBase) self).putObject(o1, o0);
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = "RFA_FILENAME_PATTERN_COLLISION_MAP";
        ((api.ch.qos.logback.core.ContextBase) self).putObject(o1, o0);
        return;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.ContextBase) self).started;
        return i0;
    }

    /** putObject(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void putObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).objectMap;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** putProperty(Ljava/lang/String;Ljava/lang/String;)V */
    public static void putProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).propertyMap;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** register(Lch/qos/logback/core/spi/LifeCycle;)V */
    public static void register(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).getLifeCycleManager();
        ((api.ch.qos.logback.core.LifeCycleManager) o0).register(arg1);
        return;
    }

    /** removeObject(Ljava/lang/String;)V */
    public static void removeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).objectMap;
        ((api.java.util.Map) o0).remove(arg1);
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.ContextBase) self).removeShutdownHook();
        o0 = ((api.ch.qos.logback.core.ContextBase) self).getLifeCycleManager();
        ((api.ch.qos.logback.core.LifeCycleManager) o0).reset();
        o0 = ((api.ch.qos.logback.core.ContextBase) self).propertyMap;
        ((api.java.util.Map) o0).clear();
        o0 = ((api.ch.qos.logback.core.ContextBase) self).objectMap;
        ((api.java.util.Map) o0).clear();
        return;
    }

    /** setName(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).name;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.ch.qos.logback.core.ContextBase) self).name;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o1 = "default";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Context has been already given a name";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    ((api.ch.qos.logback.core.ContextBase) self).name = arg1;
                    return;
            }
        }
    }

    /** setStatusManager(Lch/qos/logback/core/status/StatusManager;)V */
    public static void setStatusManager(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.ContextBase) self).sm = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "null StatusManager not allowed";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.ch.qos.logback.core.ContextBase) self).started = i0;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.ContextBase) self).stopExecutorService();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.ContextBase) self).started = i0;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.ContextBase) self).name;
        return o0;
    }
}
