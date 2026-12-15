package lowered.q3;

/** AndroidPlatformMigrationAdapterFactoryImpl.kt (q3.d) */
public final class AndroidPlatformMigrationAdapterFactoryImpl {
    /** Lo3/a; */
    public Object fsAdapter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object createDatabase;

    /** <init>(Lo3/a;Lh3/f;Lp2/M;)V */
    public static void initialize(Object self, Object fsAdapter, Object systemCallConfiguration, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.Intrinsics.f(systemCallConfiguration, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.q3.AndroidPlatformMigrationAdapterFactoryImpl$a.$allocate();
        ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl$a) o0).$init(fsAdapter, systemCallConfiguration, threading);
        ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) self).$init(fsAdapter, o0);
        return;
    }

    /** <init>(Lo3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object fsAdapter, Object createDatabase) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) self).fsAdapter = fsAdapter;
        ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) self).createDatabase = createDatabase;
        return;
    }

    /** a(Lr3/c;)Lr3/b; */
    public static Object a(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(info, o0);
                    i0 = (info instanceof api.r3.PreferencesInfo$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.r3.SharedPreferencesAdapter.$allocate();
                    info = bridge.Runtime.cast(info, api.r3.PreferencesInfo$a.class);
                    o1 = api.q3.AndroidPlatformMigrationAdapterFactoryImpl$b.e;
                    ((api.r3.SharedPreferencesAdapter) o0).$init(info, o1);
                    return o0;
                case 2:
                    info = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) info).$init();
                    throw (Throwable) info;
            }
        }
    }

    /** c(Lk3/c;)Lk3/a; */
    public static Object c(Object self, Object info) throws Throwable {
        Object o0 = null;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.f(info, o0);
        o0 = ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) self).createDatabase;
        info = ((api.kotlin.jvm.functions.Function1) o0).invoke(info);
        info = bridge.Runtime.cast(info, api.k3.DatabaseAdapter.class);
        return info;
    }

    /** d()Lo3/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) self).fsAdapter;
        return o0;
    }
}
