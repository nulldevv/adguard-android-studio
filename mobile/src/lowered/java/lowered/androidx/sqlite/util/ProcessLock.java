package lowered.androidx.sqlite.util;

/** ProcessLock.kt (androidx.sqlite.util.ProcessLock) */
public final class ProcessLock {
    /** Landroidx/sqlite/util/ProcessLock$Companion; */
    public static Object Companion;
    public static final String TAG = "SupportSQLiteLock";
    /** Ljava/util/Map; */
    public static Object threadLocksMap;
    /** Ljava/nio/channels/FileChannel; */
    public Object lockChannel;
    /** Ljava/io/File; */
    public Object lockFile;
    public boolean processLock;
    /** Ljava/util/concurrent/locks/Lock; */
    public Object threadLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.util.ProcessLock$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.util.ProcessLock$Companion) o0).$init(o1);
        api.androidx.sqlite.util.ProcessLock.Companion = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.sqlite.util.ProcessLock.threadLocksMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/io/File;Z)V */
    public static void initialize(Object self, Object name, Object lockDir, int processLock) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "lockDir";
        api.kotlin.jvm.internal.Intrinsics.g(lockDir, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.util.ProcessLock) self).processLock = processLock;
        oA3 = api.java.io.File.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(name);
        name = ".lck";
        ((api.java.lang.StringBuilder) o0).append(name);
        name = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.io.File) oA3).$init(lockDir, name);
        ((api.androidx.sqlite.util.ProcessLock) self).lockFile = oA3;
        name = api.androidx.sqlite.util.ProcessLock.Companion;
        lockDir = ((api.java.io.File) oA3).getAbsolutePath();
        oA3 = "lockFile.absolutePath";
        api.kotlin.jvm.internal.Intrinsics.f(lockDir, oA3);
        name = api.androidx.sqlite.util.ProcessLock$Companion.access$getThreadLock(name, lockDir);
        ((api.androidx.sqlite.util.ProcessLock) self).threadLock = name;
        return;
    }

    /** access$getThreadLocksMap$cp()Ljava/util/Map; */
    public static Object access$getThreadLocksMap$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.util.ProcessLock.threadLocksMap;
        return o0;
    }

    /** lock$default(Landroidx/sqlite/util/ProcessLock;ZILjava/lang/Object;)V */
    public static void lock$default(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.sqlite.util.ProcessLock) arg1).processLock;
                case 2:
                    ((api.androidx.sqlite.util.ProcessLock) arg1).lock(arg2);
                    return;
            }
        }
    }

    /** lock(Z)V */
    public static void lock(Object self, int processLock) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.sqlite.util.ProcessLock) self).threadLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    if (processLock == 0) { block = 7; continue; }
                case 1:
                    try {
                        oA1 = ((api.androidx.sqlite.util.ProcessLock) self).lockFile;
                        oA1 = ((api.java.io.File) oA1).getParentFile();
                        if (oA1 == null) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.File) oA1).mkdirs();
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA1 = api.java.io.FileOutputStream.$allocate();
                        o0 = ((api.androidx.sqlite.util.ProcessLock) self).lockFile;
                        ((api.java.io.FileOutputStream) oA1).$init(o0);
                        oA1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(oA1, o0);
                        oA1 = ((api.java.io.FileOutputStream) oA1).getChannel();
                        ((api.java.nio.channels.FileChannel) oA1).lock();
                        ((api.androidx.sqlite.util.ProcessLock) self).lockChannel = oA1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.sqlite.util.ProcessLock) self).lockChannel = o0;
                    o0 = "SupportSQLiteLock";
                    o1 = "Unable to grab file lock.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, oA1);
                case 7:
                    return;
            }
        }
    }

    /** unlock()V */
    public static void unlock(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.sqlite.util.ProcessLock) self).lockChannel;
                        if (o0 == null) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.java.nio.channels.spi.AbstractInterruptibleChannel) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    o0 = ((api.androidx.sqlite.util.ProcessLock) self).threadLock;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
            }
        }
    }
}
