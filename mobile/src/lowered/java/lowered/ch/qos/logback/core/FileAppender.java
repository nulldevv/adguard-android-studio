package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.FileAppender */
public final class FileAppender {
    public static String COLLISION_WITH_EARLIER_APPENDER_URL;
    public static final long DEFAULT_BUFFER_SIZE = 8192L;
    public boolean append;
    /** Lch/qos/logback/core/util/FileSize; */
    public Object bufferSize;
    public String fileName;
    public boolean initialized;
    public boolean lazyInit;
    public boolean prudent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        ((api.ch.qos.logback.core.OutputStreamAppender) self).$init();
        i0 = 1;
        ((api.ch.qos.logback.core.FileAppender) self).append = i0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.FileAppender) self).fileName = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.FileAppender) self).prudent = i0;
        ((api.ch.qos.logback.core.FileAppender) self).initialized = i0;
        ((api.ch.qos.logback.core.FileAppender) self).lazyInit = i0;
        o0 = api.ch.qos.logback.core.util.FileSize.$allocate();
        l1 = 8192L;
        ((api.ch.qos.logback.core.util.FileSize) o0).$init(l1);
        ((api.ch.qos.logback.core.FileAppender) self).bufferSize = o0;
        return;
    }

    /** getAbsoluteFilePath(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getAbsoluteFilePath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.EnvUtil.isAndroidOS();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    i0 = ((api.java.io.File) o0).isAbsolute();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = "DATA_DIR";
                    o0 = ((api.ch.qos.logback.core.Context) o0).getProperty(o1);
                    arg1 = api.ch.qos.logback.core.util.FileUtil.prefixRelativePath(o0, arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** safeWrite(Ljava/lang/Object;)V */
    public static void safeWrite(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).getOutputStream();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.recovery.ResilientFileOutputStream.class);
                    o1 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) o0).getChannel();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i2 = api.java.lang.Thread.interrupted();
                    i3 = 0;
                    o3 = null;
                case 3:
                    try {
                        o3 = ((api.java.nio.channels.FileChannel) o1).lock();
                        l4 = ((api.java.nio.channels.FileChannel) o1).position();
                        l6 = ((api.java.nio.channels.FileChannel) o1).size();
                        i4 = Long.compare(l6, l4);
                        if (i4 == 0) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.nio.channels.FileChannel) o1).position(l6);
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$writeOut(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    iA1 = ((api.java.nio.channels.FileLock) o3).isValid();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    ((api.java.nio.channels.FileLock) o3).release();
                case 11:
                    if (i2 == 0) { block = 19; continue; }
                case 12:
                    arg1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) arg1).interrupt();
                    block = 19; continue;
                case 13:
                    try {
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) o0).postIOFailure(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    if (o3 == null) { block = 17; continue; }
                case 15:
                    iA1 = ((api.java.nio.channels.FileLock) o3).isValid();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    ((api.java.nio.channels.FileLock) o3).release();
                case 17:
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    block = 12; continue;
                case 19:
                    return;
                case 20:
                    if (o3 == null) { block = 23; continue; }
                case 21:
                    i0 = ((api.java.nio.channels.FileLock) o3).isValid();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    ((api.java.nio.channels.FileLock) o3).release();
                case 23:
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 25:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addErrorForCollision(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void addErrorForCollision(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\' option has the same value \"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg1 = "\" as that given for appender [";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg1 = "] defined earlier.";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
        return;
    }

    /** checkForFileCollisionInPreviousFileAppenders()Z */
    public static int checkForFileCollisionInPreviousFileAppenders(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o2 = "FA_FILENAME_COLLISION_MAP";
                    o0 = ((api.ch.qos.logback.core.Context) o0).getObject(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    o5 = ((api.java.util.Map$Entry) o3).getValue();
                    i4 = ((api.java.lang.String) o4).$equals(o5);
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    o1 = ((api.java.util.Map$Entry) o3).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = "File";
                    ((api.ch.qos.logback.core.FileAppender) self).addErrorForCollision(o4, o1, o3);
                    i1 = 1;
                    block = 5; continue;
                case 8:
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    o3 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    ((api.java.util.Map) o0).put(o2, o3);
                case 10:
                    return i1;
            }
        }
    }

    /** getFile()Ljava/lang/String; */
    public static Object getFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
        return o0;
    }

    /** getLazy()Z */
    public static int getLazy(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.FileAppender) self).lazyInit;
        return i0;
    }

    /** isAppend()Z */
    public static int isAppend(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.FileAppender) self).append;
        return i0;
    }

    /** isPrudent()Z */
    public static int isPrudent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.FileAppender) self).prudent;
        return i0;
    }

    /** openFile(Ljava/lang/String;)Z */
    public static int openFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.FileAppender) self).getAbsoluteFilePath(arg1);
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 1:
                    try {
                        o0 = api.java.io.File.$allocate();
                        ((api.java.io.File) o0).$init(arg1);
                        iA1 = api.ch.qos.logback.core.util.FileUtil.createMissingParentDirectories(o0);
                        if (iA1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o1 = "Failed to create parent directories for [";
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        o1 = ((api.java.io.File) o0).getAbsolutePath();
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        o1 = "]";
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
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
                        arg1 = api.ch.qos.logback.core.recovery.ResilientFileOutputStream.$allocate();
                        i1 = ((api.ch.qos.logback.core.FileAppender) self).append;
                        o2 = ((api.ch.qos.logback.core.FileAppender) self).bufferSize;
                        l2 = ((api.ch.qos.logback.core.util.FileSize) o2).getSize();
                        ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) arg1).$init(o0, i1, l2);
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) arg1).setContext(o0);
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).setOutputStream(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) arg1).unlock();
                    iA1 = 1;
                    return iA1;
                case 6:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** rawFileProperty()Ljava/lang/String; */
    public static Object rawFileProperty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
        return o0;
    }

    /** setAppend(Z)V */
    public static void setAppend(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.FileAppender) self).append = arg1;
        return;
    }

    /** setBufferSize(Lch/qos/logback/core/util/FileSize;)V */
    public static void setBufferSize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Setting bufferSize to [";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.util.FileSize) arg1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
        ((api.ch.qos.logback.core.FileAppender) self).bufferSize = arg1;
        return;
    }

    /** setFile(Ljava/lang/String;)V */
    public static void setFile(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    ((api.ch.qos.logback.core.FileAppender) self).fileName = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setLazy(Z)V */
    public static void setLazy(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.FileAppender) self).lazyInit = arg1;
        return;
    }

    /** setPrudent(Z)V */
    public static void setPrudent(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.FileAppender) self).prudent = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.FileAppender) self).getFile();
                    o1 = "]";
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.FileAppender) self).getAbsoluteFilePath(o0);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "File property is set to [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    i1 = ((api.ch.qos.logback.core.FileAppender) self).prudent;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.ch.qos.logback.core.FileAppender) self).isAppend();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    ((api.ch.qos.logback.core.FileAppender) self).setAppend(i1);
                    o1 = "Setting \"Append\" property to true on account of \"Prudent\" mode";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o1);
                case 4:
                    i1 = ((api.ch.qos.logback.core.FileAppender) self).lazyInit;
                    if (i1 != 0) { block = 11; continue; }
                case 5:
                    i1 = ((api.ch.qos.logback.core.FileAppender) self).checkForFileCollisionInPreviousFileAppenders();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o0 = "Collisions detected with FileAppender/RollingAppender instances defined earlier. Aborting.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.ch.qos.logback.core.FileAppender.COLLISION_WITH_EARLIER_APPENDER_URL;
                case 7:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    block = 14; continue;
                case 8:
                    try {
                        ((api.ch.qos.logback.core.FileAppender) self).openFile(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "openFile(";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ",";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).append;
                    ((api.java.lang.StringBuilder) o2).append$2(i0);
                    o0 = ") failed";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, o1);
                    block = 14; continue;
                case 11:
                    o0 = api.ch.qos.logback.core.NOPOutputStream.$allocate();
                    ((api.ch.qos.logback.core.NOPOutputStream) o0).$init();
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).setOutputStream(o0);
                case 12:
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$start();
                    block = 14; continue;
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "\"File\" property not set for appender named [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 7; continue;
                case 14:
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
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$stop();
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.util.ContextUtil.getFilenameCollisionMap(o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.util.Map) o0).remove(o1);
                case 4:
                    return;
            }
        }
    }

    /** subAppend(Ljava/lang/Object;)V */
    public static void subAppend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).initialized;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).lazyInit;
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    i0 = 1;
                    ((api.ch.qos.logback.core.FileAppender) self).initialized = i0;
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).checkForFileCollisionInPreviousFileAppenders();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "Collisions detected with FileAppender/RollingAppender instances defined earlier. Aborting.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.ch.qos.logback.core.FileAppender.COLLISION_WITH_EARLIER_APPENDER_URL;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    block = 7; continue;
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.FileAppender) self).getFile();
                        ((api.ch.qos.logback.core.FileAppender) self).openFile(o0);
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$start();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "openFile(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.FileAppender) self).fileName;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ",";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.ch.qos.logback.core.FileAppender) self).append;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    o2 = ") failed";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 7:
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$subAppend(arg1);
                    return;
            }
        }
    }

    /** writeOut(Ljava/lang/Object;)V */
    public static void writeOut(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.FileAppender) self).prudent;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.FileAppender) self).safeWrite(arg1);
                    block = 3; continue;
                case 2:
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).$parent$writeOut(arg1);
                case 3:
                    return;
            }
        }
    }
}
