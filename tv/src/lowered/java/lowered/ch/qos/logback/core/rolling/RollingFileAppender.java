package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.RollingFileAppender */
public final class RollingFileAppender {
    public static String COLLISION_URL;
    public static String MORE_INFO_PREFIX;
    public static String RFA_LATE_FILE_URL;
    public static String RFA_NO_RP_URL;
    public static String RFA_NO_TP_URL;
    /** Ljava/io/File; */
    public Object currentlyActiveFile;
    /** Lch/qos/logback/core/rolling/RollingPolicy; */
    public Object rollingPolicy;
    /** Lch/qos/logback/core/rolling/TriggeringPolicy; */
    public Object triggeringPolicy;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.FileAppender) self).$init();
        return;
    }

    /** attemptOpenFile()V */
    public static void attemptOpenFile(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicy) o0).getActiveFileName();
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(o0);
                        ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).currentlyActiveFile = o1;
                        ((api.ch.qos.logback.core.FileAppender) self).openFile(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "setFile(";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ", false) call failed.";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** attemptRollover()V */
    public static void attemptRollover(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                        ((api.ch.qos.logback.core.rolling.RollingPolicy) o0).rollover();
                    } catch (caught.api.ch.qos.logback.core.rolling.RolloverFailure error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = "RolloverFailure occurred. Deferring roll-over.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    i0 = 1;
                    ((api.ch.qos.logback.core.FileAppender) self).append = i0;
                case 3:
                    return;
            }
        }
    }

    /** checkForCollisionsInPreviousRollingFileAppenders()Z */
    public static int checkForCollisionsInPreviousRollingFileAppenders(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    i1 = (o0 instanceof api.ch.qos.logback.core.rolling.RollingPolicyBase ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.RollingPolicyBase.class);
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    i0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).innerCheckForFileNamePatternCollisionInPreviousRFA(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** checkForFileAndPatternCollisions()Z */
    public static int checkForFileAndPatternCollisions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    i1 = (o0 instanceof api.ch.qos.logback.core.rolling.RollingPolicyBase ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.RollingPolicyBase.class);
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).toRegex();
                    o1 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    i0 = ((api.java.lang.String) o1).matches(o0);
                    return i0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** innerCheckForFileNamePatternCollisionInPreviousRFA(Lch/qos/logback/core/rolling/helper/FileNamePattern;)Z */
    public static int innerCheckForFileNamePatternCollisionInPreviousRFA(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = "RFA_FILENAME_PATTERN_COLLISION_MAP";
                    o0 = ((api.ch.qos.logback.core.Context) o0).getObject(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getValue();
                    i4 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).$equals(o4);
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    o1 = ((api.java.util.Map$Entry) o3).getValue();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.rolling.helper.FileNamePattern.class);
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).$toString();
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = "FileNamePattern";
                    ((api.ch.qos.logback.core.FileAppender) self).addErrorForCollision(o4, o1, o3);
                    i1 = 1;
                    block = 3; continue;
                case 6:
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.util.Map) o0).put(o2, arg1);
                case 8:
                    return i1;
            }
        }
    }

    /** getFile()Ljava/lang/String; */
    public static Object getFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicy) o0).getActiveFileName();
        return o0;
    }

    /** getRollingPolicy()Lch/qos/logback/core/rolling/RollingPolicy; */
    public static Object getRollingPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
        return o0;
    }

    /** getTriggeringPolicy()Lch/qos/logback/core/rolling/TriggeringPolicy; */
    public static Object getTriggeringPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
        return o0;
    }

    /** rollover()V */
    public static void rollover(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 1:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).closeOutputStream();
                        ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).attemptRollover();
                        ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).attemptOpenFile();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** setFile(Ljava/lang/String;)V */
    public static void setFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "File property must be set before any triggeringPolicy or rollingPolicy properties";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.MORE_INFO_PREFIX;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.RFA_LATE_FILE_URL;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                case 4:
                    ((api.ch.qos.logback.core.FileAppender) self).$parent$setFile(arg1);
                    return;
            }
        }
    }

    /** setRollingPolicy(Lch/qos/logback/core/rolling/RollingPolicy;)V */
    public static void setRollingPolicy(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy = arg1;
                    i0 = (arg1 instanceof api.ch.qos.logback.core.rolling.TriggeringPolicy ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.rolling.TriggeringPolicy.class);
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setTriggeringPolicy(Lch/qos/logback/core/rolling/TriggeringPolicy;)V */
    public static void setTriggeringPolicy(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy = arg1;
                    i0 = (arg1 instanceof api.ch.qos.logback.core.rolling.RollingPolicy ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.rolling.RollingPolicy.class);
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy = arg1;
                case 2:
                    return;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No TriggeringPolicy was set for the RollingFileAppender named ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.MORE_INFO_PREFIX;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.RFA_NO_TP_URL;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    return;
                case 2:
                    i0 = ((api.ch.qos.logback.core.spi.LifeCycle) o0).isStarted();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "TriggeringPolicy has not started. RollingFileAppender will not start";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    return;
                case 4:
                    i0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).checkForCollisionsInPreviousRollingFileAppenders();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "Collisions detected with FileAppender/RollingAppender instances defined earlier. Aborting.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.MORE_INFO_PREFIX;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.FileAppender.COLLISION_WITH_EARLIER_APPENDER_URL;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 6:
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).append;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "Append mode is mandatory for RollingFileAppender. Defaulting to append=true.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    i0 = 1;
                    ((api.ch.qos.logback.core.FileAppender) self).append = i0;
                case 8:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No RollingPolicy was set for the RollingFileAppender named ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.MORE_INFO_PREFIX;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.RFA_NO_RP_URL;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 10:
                    i0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).checkForFileAndPatternCollisions();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = "File property collides with fileNamePattern. Aborting.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.MORE_INFO_PREFIX;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.ch.qos.logback.core.rolling.RollingFileAppender.COLLISION_URL;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 12:
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).isPrudent();
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = ((api.ch.qos.logback.core.FileAppender) self).rawFileProperty();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = "Setting \"File\" property to null on account of prudent mode";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).setFile(o0);
                case 15:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicy) o0).getCompressionMode();
                    o1 = api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE;
                    if (o0 == o1) { block = 17; continue; }
                case 16:
                    o0 = "Compression is not supported in prudent mode. Aborting";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 17:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).getFile();
                    ((api.java.io.File) o0).$init(o1);
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).currentlyActiveFile = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Active log file name: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).getFile();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    ((api.ch.qos.logback.core.FileAppender) self).$parent$start();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.FileAppender) self).$parent$stop();
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollingPolicy;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.spi.LifeCycle) o0).stop();
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.spi.LifeCycle) o0).stop();
                case 4:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.util.ContextUtil.getFilenamePatternCollisionMap(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.util.Map) o0).remove(o1);
                case 7:
                    return;
            }
        }
    }

    /** subAppend(Ljava/lang/Object;)V */
    public static void subAppend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).triggeringPolicy;
                        o2 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).currentlyActiveFile;
                        i1 = ((api.ch.qos.logback.core.rolling.TriggeringPolicy) o1).isTriggeringEvent(o2, arg1);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).rollover();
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
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    ((api.ch.qos.logback.core.FileAppender) self).$parent$subAppend(arg1);
                    return;
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }
}
