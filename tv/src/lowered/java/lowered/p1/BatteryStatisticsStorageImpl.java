package lowered.p1;

/** BatteryStatisticsStorageImpl.kt (p1.b) */
public final class BatteryStatisticsStorageImpl {
    /** Lp1/b$a; */
    public static Object e;
    /** Lo3/a; */
    public Object fsAdapter;
    public String usageHistoryFileName;
    /** Ljava/util/concurrent/locks/ReentrantReadWriteLock; */
    public Object rwLock;
    /** Lm6/g; */
    public Object usageHistoryFileUrl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p1.BatteryStatisticsStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p1.BatteryStatisticsStorageImpl$a) o0).$init(o1);
        api.p1.BatteryStatisticsStorageImpl.e = o0;
        return;
    }

    /** <init>(Lo3/a;)V */
    public static void initialize(Object self, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p1.BatteryStatisticsStorageImpl) self).fsAdapter = fsAdapter;
        fsAdapter = "battery.dat";
        ((api.p1.BatteryStatisticsStorageImpl) self).usageHistoryFileName = fsAdapter;
        fsAdapter = api.java.util.concurrent.locks.ReentrantReadWriteLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantReadWriteLock) fsAdapter).$init();
        ((api.p1.BatteryStatisticsStorageImpl) self).rwLock = fsAdapter;
        fsAdapter = api.p1.BatteryStatisticsStorageImpl$d.$allocate();
        ((api.p1.BatteryStatisticsStorageImpl$d) fsAdapter).$init(self);
        fsAdapter = api.m6.h.a(fsAdapter);
        ((api.p1.BatteryStatisticsStorageImpl) self).usageHistoryFileUrl = fsAdapter;
        return;
    }

    /** c(Lp1/b;)Lo3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.p1.BatteryStatisticsStorageImpl) arg1).fsAdapter;
        return arg1;
    }

    /** d(Lp1/b;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.p1.BatteryStatisticsStorageImpl) arg1).usageHistoryFileName;
        return arg1;
    }

    /** a(ILn/b;)V */
    public static void a(Object self, int rotateAfterHours, Object statistics) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statistics";
                    api.kotlin.jvm.internal.Intrinsics.f(statistics, o0);
                    o0 = ((api.p1.BatteryStatisticsStorageImpl) self).rwLock;
                    o1 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).readLock();
                    i2 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).getWriteHoldCount();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).getReadHoldCount();
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    i4 = i3;
                case 4:
                    if (i4 >= i2) { block = 6; continue; }
                case 5:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).unlock();
                    i4 = i4 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).lock();
                case 7:
                    try {
                        l4 = api.java.lang.System.currentTimeMillis();
                        i6 = 0x36ee80;
                        rotateAfterHours = rotateAfterHours * i6;
                        l6 = (long) rotateAfterHours;
                        l4 = l4 - l6;
                        oA1 = api.p1.BatteryStatisticsStorageImpl$c.$allocate();
                        ((api.p1.BatteryStatisticsStorageImpl$c) oA1).$init(l4);
                        oA1 = ((api.p1.BatteryStatisticsStorageImpl) self).e(oA1);
                        if (oA1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA1 = api.n6.q.m();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o4 = api.n6.q.b1(oA1);
                        ((api.java.util.List) o4).add(statistics);
                        oA1 = ((api.p1.BatteryStatisticsStorageImpl) self).fsAdapter;
                        statistics = ((api.p1.BatteryStatisticsStorageImpl) self).getUsageHistoryFileUrl();
                        o5 = "\n";
                        o10 = api.p1.BatteryStatisticsStorageImpl$b.e;
                        i11 = 30;
                        i12 = 0;
                        o12 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i9 = 0;
                        o9 = null;
                        o4 = api.n6.q.v0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                        ((api.o3.FileSystemAdapter) oA1).l(statistics, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    if (i3 >= i2) { block = 13; continue; }
                case 12:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).lock();
                    i3 = i3 + 1;
                    block = 11; continue;
                case 13:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).unlock();
                    return;
                case 14:
                    if (i3 >= i2) { block = 16; continue; }
                case 15:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).lock();
                    i3 = i3 + 1;
                    block = 14; continue;
                case 16:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p1.BatteryStatisticsStorageImpl) self).fsAdapter;
        o1 = ((api.p1.BatteryStatisticsStorageImpl) self).getUsageHistoryFileUrl();
        o2 = "";
        ((api.o3.FileSystemAdapter) o0).l(o1, o2);
        return;
    }

    /** e(Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object e(Object self, Object transform) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p1.BatteryStatisticsStorageImpl) self).fsAdapter;
                    o1 = ((api.p1.BatteryStatisticsStorageImpl) self).getUsageHistoryFileUrl();
                    o0 = ((api.o3.FileSystemAdapter) o0).p(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.n.BatteryUsageStatHistoryItem.h;
                    o3 = ((api.n.BatteryUsageStatHistoryItem$a) o4).a(o3);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.kotlin.jvm.functions.Function1) transform).invoke(o3);
                    o3 = bridge.Runtime.cast(o3, api.n.BatteryUsageStatHistoryItem.class);
                    block = 6; continue;
                case 5:
                    o3 = o1;
                case 6:
                    if (o3 == null) { block = 2; continue; }
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 8:
                    o1 = o2;
                case 9:
                    return o1;
            }
        }
    }

    /** f()Lo3/c; */
    public static Object getUsageHistoryFileUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.BatteryStatisticsStorageImpl) self).usageHistoryFileUrl;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o3.Url.class);
        return o0;
    }
}
