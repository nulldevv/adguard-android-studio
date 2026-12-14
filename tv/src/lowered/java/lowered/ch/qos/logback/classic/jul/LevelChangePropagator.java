package lowered.ch.qos.logback.classic.jul;

/** ch.qos.logback.classic.jul.LevelChangePropagator */
public final class LevelChangePropagator {
    public boolean isStarted;
    /** Ljava/util/Set; */
    public Object julLoggerSet;
    public boolean resetJUL;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).julLoggerSet = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).isStarted = i0;
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).resetJUL = i0;
        return;
    }

    /** propagate(Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;)V */
    public static void propagate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Propagating ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        o1 = " level on ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o1 = " onto the JUL framework";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
        arg1 = api.ch.qos.logback.classic.jul.JULHelper.asJULLogger(arg1);
        o0 = ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).julLoggerSet;
        ((api.java.util.Set) o0).add(arg1);
        arg2 = api.ch.qos.logback.classic.jul.JULHelper.asJULLevel(arg2);
        ((api.java.util.logging.Logger) arg1).setLevel(arg2);
        return;
    }

    /** propagateExistingLoggerLevels()V */
    public static void propagateExistingLoggerLevels(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.LoggerContext.class);
                    o0 = ((api.ch.qos.logback.classic.LoggerContext) o0).getLoggerList();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.Logger.class);
                    o2 = ((api.ch.qos.logback.classic.Logger) o1).getLevel();
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o2 = ((api.ch.qos.logback.classic.Logger) o1).getLevel();
                    ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).propagate(o1, o2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** isResetResistant()Z */
    public static int isResetResistant(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).isStarted;
        return i0;
    }

    /** onLevelChange(Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;)V */
    public static void onLevelChange(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).propagate(arg1, arg2);
        return;
    }

    /** onReset(Lch/qos/logback/classic/LoggerContext;)V */
    public static void onReset(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStart(Lch/qos/logback/classic/LoggerContext;)V */
    public static void onStart(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStop(Lch/qos/logback/classic/LoggerContext;)V */
    public static void onStop(Object self, Object arg1) throws Throwable {
        return;
    }

    /** resetJULLevels()V */
    public static void resetJULLevels(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.logging.LogManager.getLogManager();
                    o1 = ((api.java.util.logging.LogManager) o0).getLoggerNames();
                case 1:
                    i2 = ((api.java.util.Enumeration) o1).hasMoreElements();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Enumeration) o1).nextElement();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.java.util.logging.LogManager) o0).getLogger(o2);
                    i4 = api.ch.qos.logback.classic.jul.JULHelper.isRegularNonRootLogger(o3);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o4 = ((api.java.util.logging.Logger) o3).getLevel();
                    if (o4 == null) { block = 1; continue; }
                case 4:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Setting level of jul logger [";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = "] to null";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.logging.Logger) o3).setLevel(o2);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setResetJUL(Z)V */
    public static void setResetJUL(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).resetJUL = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).resetJUL;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).resetJULLevels();
                case 2:
                    ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).propagateExistingLoggerLevels();
                    i0 = 1;
                    ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).isStarted = i0;
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.jul.LevelChangePropagator) self).isStarted = i0;
        return;
    }
}
