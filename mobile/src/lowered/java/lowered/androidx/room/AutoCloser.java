package lowered.androidx.room;

/** AutoCloser.kt (androidx.room.AutoCloser) */
public final class AutoCloser {
    /** Landroidx/room/AutoCloser$Companion; */
    public static Object Companion;
    public static final String autoCloseBug = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";
    public long autoCloseTimeoutInMs;
    /** Ljava/lang/Runnable; */
    public Object autoCloser;
    /** Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public Object delegateDatabase;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public Object delegateOpenHelper;
    /** Ljava/lang/Runnable; */
    public Object executeAutoCloser;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Landroid/os/Handler; */
    public Object handler;
    public long lastDecrementRefCountTimeStamp;
    /** Ljava/lang/Object; */
    public Object lock;
    public boolean manuallyClosed;
    /** Ljava/lang/Runnable; */
    public Object onAutoCloseCallback;
    public int refCount;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.AutoCloser$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.AutoCloser$Companion) o0).$init(o1);
        api.androidx.room.AutoCloser.Companion = o0;
        return;
    }

    /** <init>(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, long autoCloseTimeoutAmount, Object autoCloseTimeUnit, Object autoCloseExecutor) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "autoCloseTimeUnit";
        api.kotlin.jvm.internal.Intrinsics.g(autoCloseTimeUnit, o0);
        o0 = "autoCloseExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(autoCloseExecutor, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) o0).$init(o1);
        ((api.androidx.room.AutoCloser) self).handler = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.room.AutoCloser) self).lock = o0;
        autoCloseTimeoutAmount = ((api.java.util.concurrent.TimeUnit) autoCloseTimeUnit).toMillis(autoCloseTimeoutAmount);
        ((api.androidx.room.AutoCloser) self).autoCloseTimeoutInMs = autoCloseTimeoutAmount;
        ((api.androidx.room.AutoCloser) self).executor = autoCloseExecutor;
        autoCloseTimeoutAmount = api.android.os.SystemClock.uptimeMillis();
        ((api.androidx.room.AutoCloser) self).lastDecrementRefCountTimeStamp = autoCloseTimeoutAmount;
        oA1 = api.androidx.room.a.$allocate();
        ((api.androidx.room.a) oA1).$init(self);
        ((api.androidx.room.AutoCloser) self).executeAutoCloser = oA1;
        oA1 = api.androidx.room.b.$allocate();
        ((api.androidx.room.b) oA1).$init(self);
        ((api.androidx.room.AutoCloser) self).autoCloser = oA1;
        return;
    }

    /** a(Landroidx/room/AutoCloser;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.room.AutoCloser.executeAutoCloser$lambda$0(arg1);
        return;
    }

    /** autoCloser$lambda$3(Landroidx/room/AutoCloser;)V */
    public static void autoCloser$lambda$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.room.AutoCloser) arg1).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        l1 = api.android.os.SystemClock.uptimeMillis();
                        l3 = ((api.androidx.room.AutoCloser) arg1).lastDecrementRefCountTimeStamp;
                        l1 = l1 - l3;
                        l3 = ((api.androidx.room.AutoCloser) arg1).autoCloseTimeoutInMs;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    i1 = Long.compare(l1, l3);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        i1 = ((api.androidx.room.AutoCloser) arg1).refCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) arg1).onAutoCloseCallback;
                        i2 = 0;
                        o2 = null;
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        ((api.java.lang.Runnable) o1).run();
                        o1 = api.e7.Unit.a;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o1 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        if (o1 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) arg1).delegateDatabase;
                        if (o1 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        i3 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).isOpen();
                        if (i3 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.Closeable) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        ((api.androidx.room.AutoCloser) arg1).delegateDatabase = o2;
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o0);
                    return;
                case 17:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568";
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalStateException) arg1).$init(o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Landroidx/room/AutoCloser;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.room.AutoCloser.autoCloser$lambda$3(arg1);
        return;
    }

    /** executeAutoCloser$lambda$0(Landroidx/room/AutoCloser;)V */
    public static void executeAutoCloser$lambda$0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.androidx.room.AutoCloser) arg1).executor;
        arg1 = ((api.androidx.room.AutoCloser) arg1).autoCloser;
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        return;
    }

    /** closeDatabaseIfOpen()V */
    public static void closeDatabaseIfOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoCloser) self).lock;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.androidx.room.AutoCloser) self).manuallyClosed = i1;
                        o1 = ((api.androidx.room.AutoCloser) self).delegateDatabase;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.Closeable) o1).close();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.room.AutoCloser) self).delegateDatabase = o1;
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** decrementCountAndScheduleClose()V */
    public static void decrementCountAndScheduleClose(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoCloser) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.room.AutoCloser) self).refCount;
                        if (i1 <= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i1 = i1 + -1;
                        ((api.androidx.room.AutoCloser) self).refCount = i1;
                        if (i1 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) self).delegateDatabase;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) self).handler;
                        o2 = ((api.androidx.room.AutoCloser) self).executeAutoCloser;
                        l3 = ((api.androidx.room.AutoCloser) self).autoCloseTimeoutInMs;
                        ((api.android.os.Handler) o1).postDelayed(o2, l3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    try {
                        o1 = "ref count is 0 or lower but we\'re supposed to decrement";
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** executeRefCountingFunction(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object executeRefCountingFunction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoCloser) self).incrementCountAndEnsureDbIsOpen();
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.AutoCloser) self).decrementCountAndScheduleClose();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.room.AutoCloser) self).decrementCountAndScheduleClose();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDelegateDatabase$room_runtime_release()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getDelegateDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.AutoCloser) self).delegateDatabase;
        return o0;
    }

    /** getDelegateOpenHelper()Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object getDelegateOpenHelper(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoCloser) self).delegateOpenHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "delegateOpenHelper";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getLastDecrementRefCountTimeStamp$room_runtime_release()J */
    public static long getLastDecrementRefCountTimeStamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.room.AutoCloser) self).lastDecrementRefCountTimeStamp;
        return l0;
    }

    /** getOnAutoCloseCallback$room_runtime_release()Ljava/lang/Runnable; */
    public static Object getOnAutoCloseCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.AutoCloser) self).onAutoCloseCallback;
        return o0;
    }

    /** getRefCount$room_runtime_release()I */
    public static int getRefCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.AutoCloser) self).refCount;
        return i0;
    }

    /** getRefCountForTest$room_runtime_release()I */
    public static int getRefCountForTest(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoCloser) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.room.AutoCloser) self).refCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** incrementCountAndEnsureDbIsOpen()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object incrementCountAndEnsureDbIsOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoCloser) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) self).handler;
                        o2 = ((api.androidx.room.AutoCloser) self).executeAutoCloser;
                        ((api.android.os.Handler) o1).removeCallbacks(o2);
                        i1 = ((api.androidx.room.AutoCloser) self).refCount;
                        i1 = i1 + 1;
                        ((api.androidx.room.AutoCloser) self).refCount = i1;
                        i1 = ((api.androidx.room.AutoCloser) self).manuallyClosed;
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) self).delegateDatabase;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).isOpen();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    o1 = caughtError;
                    block = 10; continue;
                case 7:
                    try {
                        o1 = ((api.androidx.room.AutoCloser) self).getDelegateOpenHelper();
                        o1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o1).getWritableDatabase();
                        ((api.androidx.room.AutoCloser) self).delegateDatabase = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 9:
                    try {
                        o1 = "Attempting to open already closed database.";
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** init(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V */
    public static void init(Object self, Object delegateOpenHelper) throws Throwable {
        Object o0 = null;
        o0 = "delegateOpenHelper";
        api.kotlin.jvm.internal.Intrinsics.g(delegateOpenHelper, o0);
        ((api.androidx.room.AutoCloser) self).setDelegateOpenHelper(delegateOpenHelper);
        return;
    }

    /** isActive()Z */
    public static int isActive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.AutoCloser) self).manuallyClosed;
        i0 = i0 ^ 1;
        return i0;
    }

    /** setAutoCloseCallback(Ljava/lang/Runnable;)V */
    public static void setAutoCloseCallback(Object self, Object onAutoClose) throws Throwable {
        Object o0 = null;
        o0 = "onAutoClose";
        api.kotlin.jvm.internal.Intrinsics.g(onAutoClose, o0);
        ((api.androidx.room.AutoCloser) self).onAutoCloseCallback = onAutoClose;
        return;
    }

    /** setDelegateDatabase$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void setDelegateDatabase(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.AutoCloser) self).delegateDatabase = arg1;
        return;
    }

    /** setDelegateOpenHelper(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V */
    public static void setDelegateOpenHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.room.AutoCloser) self).delegateOpenHelper = arg1;
        return;
    }

    /** setLastDecrementRefCountTimeStamp$room_runtime_release(J)V */
    public static void setLastDecrementRefCountTimeStamp(Object self, long arg1) throws Throwable {
        ((api.androidx.room.AutoCloser) self).lastDecrementRefCountTimeStamp = arg1;
        return;
    }

    /** setOnAutoCloseCallback$room_runtime_release(Ljava/lang/Runnable;)V */
    public static void setOnAutoCloseCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.AutoCloser) self).onAutoCloseCallback = arg1;
        return;
    }

    /** setRefCount$room_runtime_release(I)V */
    public static void setRefCount(Object self, int arg1) throws Throwable {
        ((api.androidx.room.AutoCloser) self).refCount = arg1;
        return;
    }
}
