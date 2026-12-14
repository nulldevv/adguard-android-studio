package lowered.L3;

/** L3.c */
public final class c {
    /** LL3/c$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    public String a;
    /** LL3/b; */
    public Object b;
    /** Landroidx/work/WorkManager; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L3.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L3.c$a) o0).$init(o1);
        api.L3.c.d = o0;
        o0 = api.C3.q.a;
        o1 = api.L3.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.L3.c.e = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;LL3/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "versionTag";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L3.c) self).a = arg2;
        ((api.L3.c) self).b = arg3;
        arg1 = api.androidx.work.WorkManager.getInstance(arg1);
        arg2 = "getInstance(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.L3.c) self).c = arg1;
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.L3.c.e;
        return o0;
    }

    /** b([LL3/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.L3.c) self).a;
                    o4 = ((api.L3.c) self).c;
                    o2 = ((api.L3.a) o2).getTag();
                    o2 = ((api.androidx.work.WorkManager) o4).getWorkInfosByTag(o2);
                    o4 = "getWorkInfosByTag(...)";
                    api.kotlin.jvm.internal.p.f(o2, o4);
                    ((api.L3.c) self).e(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c([LL3/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.L3.a) o2).getTag();
                    o4 = api.L3.c.e;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Cancelling job by tag \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o6 = "\'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o4).info(o5);
                case 3:
                    try {
                        o5 = ((api.L3.c) self).c;
                        o3 = ((api.androidx.work.WorkManager) o5).cancelAllWorkByTag(o3);
                        o3 = ((api.androidx.work.Operation) o3).getResult();
                        ((api.java.util.concurrent.Future) o3).get();
                        o3 = ((api.L3.c) self).c;
                        o3 = ((api.androidx.work.WorkManager) o3).pruneWork();
                        o3 = ((api.androidx.work.Operation) o3).getResult();
                        ((api.java.util.concurrent.Future) o3).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o3 = caughtError;
                    o2 = ((api.L3.a) o2).getTag();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Error while cancelling job by tag ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o4).error(o2, o3);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** d(Ljava/util/UUID;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.L3.c.e;
                case 3:
                    try {
                        o1 = ((api.L3.c) self).c;
                        o1 = ((api.androidx.work.WorkManager) o1).cancelWorkById(arg1);
                        o1 = ((api.androidx.work.Operation) o1).getResult();
                        ((api.java.util.concurrent.Future) o1).get();
                        o1 = ((api.L3.c) self).c;
                        o1 = ((api.androidx.work.WorkManager) o1).pruneWork();
                        o1 = ((api.androidx.work.Operation) o1).getResult();
                        ((api.java.util.concurrent.Future) o1).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while cancelling job by UUID ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 6:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;La6/a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tag";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "future";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = ((api.java.util.concurrent.Future) arg2).get();
                    o0 = "get(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.WorkInfo.class);
                    o2 = ((api.androidx.work.WorkInfo) o1).getTags();
                    i2 = ((api.java.util.Set) o2).contains(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.work.WorkInfo) o1).getId();
                case 5:
                    if (o1 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 7:
                    arg2 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.UUID.class);
                    o1 = api.L3.c.e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting old job ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o3 = " since it does not have tag ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).info(o2);
                case 10:
                    try {
                        o2 = ((api.L3.c) self).c;
                        ((api.androidx.work.WorkManager) o2).cancelWorkById(o0);
                        o0 = ((api.L3.c) self).c;
                        ((api.androidx.work.WorkManager) o0).pruneWork();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 8; continue;
                case 12:
                    o0 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while deleting jobs without tag ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(o2, o0);
                    block = 8; continue;
                case 13:
                    return;
            }
        }
    }

    /** f(LL3/a;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.L3.c.e;
                case 1:
                    try {
                        o1 = ((api.L3.c) self).c;
                        arg1 = ((api.L3.a) arg1).getTag();
                        arg1 = ((api.androidx.work.WorkManager) o1).getWorkInfosByTag(arg1);
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                        o1 = "get(...)";
                        api.kotlin.jvm.internal.p.f(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.WorkInfo.class);
                        o3 = ((api.androidx.work.WorkInfo) o2).getState();
                        o4 = api.L3.c$b.a;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i3 = ((int[]) o4)[i3];
                        switch (i3) {
                            case 1: block = 7; continue;
                            case 2: block = 7; continue;
                            case 3: block = 7; continue;
                            case 4: block = 7; continue;
                            case 5: block = 6; continue;
                            case 6: block = 6; continue;
                        }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = api.e7.l.$allocate();
                        ((api.e7.l) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.Collection) o1).add(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        iA1 = ((api.java.util.Collection) o1).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    iA1 = iA1 ^ 1;
                    block = 12; continue;
                case 11:
                    o1 = "Error while checking if job is pending";
                    ((api.C3.n) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 12:
                    return iA1;
            }
        }
    }

    /** g([LL3/a;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 11; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.L3.c) self).b;
                    o3 = ((api.L3.b) o3).a(o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.L3.c.e;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Job with id ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " does not exist";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.n) o3).error(o2);
                    block = 10; continue;
                case 4:
                    i4 = ((api.L3.c) self).f(o2);
                    if (i4 != 0) { block = 10; continue; }
                case 5:
                    i4 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.b) o3).a();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.b) o3).e();
                    o4 = api.L3.c.e;
                    o5 = ((api.L3.a) o2).getTag();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Scheduling job for id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o4).info(o5);
                case 7:
                    try {
                        o5 = ((api.L3.c) self).c;
                        o3 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.b) o3).b();
                        o6 = ((api.L3.c) self).a;
                        o3 = ((api.androidx.work.WorkRequest$Builder) o3).addTag(o6);
                        o3 = bridge.Runtime.cast(o3, api.androidx.work.PeriodicWorkRequest$Builder.class);
                        o3 = ((api.androidx.work.WorkRequest$Builder) o3).build();
                        ((api.androidx.work.WorkManager) o5).enqueue(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o3 = caughtError;
                    o2 = ((api.L3.a) o2).getTag();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Error while enqueuing job for id ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o4).error(o2, o3);
                case 10:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }
}
