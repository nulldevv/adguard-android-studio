package lowered.n4;

/** AndroidPlatformMigrationAdapterFactoryImpl.kt (n4.d) */
public final class AndroidPlatformMigrationAdapterFactoryImpl {
    /** Ll4/c; */
    public Object fsAdapter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object createDatabase;

    /** <init>(Ll4/c;Le4/f;Lm3/N;)V */
    public static void initialize(Object self, Object fsAdapter, Object systemCallConfiguration, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(systemCallConfiguration, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.n4.AndroidPlatformMigrationAdapterFactoryImpl$a.$allocate();
        ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl$a) o0).$init(fsAdapter, systemCallConfiguration, threading);
        ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) self).$init(fsAdapter, o0);
        return;
    }

    /** <init>(Ll4/c;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object fsAdapter, Object createDatabase) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) self).fsAdapter = fsAdapter;
        ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) self).createDatabase = createDatabase;
        return;
    }

    /** a(Lh4/c;)Lh4/a; */
    public static Object a(Object self, Object info) throws Throwable {
        Object o0 = null;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.g(info, o0);
        o0 = ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) self).createDatabase;
        info = ((api.kotlin.jvm.functions.Function1) o0).invoke(info);
        info = bridge.Runtime.cast(info, api.h4.DatabaseAdapter.class);
        return info;
    }

    /** d()Ll4/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) self).fsAdapter;
        return o0;
    }

    /** e(Lo4/c;)Lo4/b; */
    public static Object e(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.g(info, o0);
                    i0 = (info instanceof api.o4.PreferencesInfo$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.o4.SharedPreferencesAdapter.$allocate();
                    info = bridge.Runtime.cast(info, api.o4.PreferencesInfo$a.class);
                    o1 = api.n4.AndroidPlatformMigrationAdapterFactoryImpl$b.e;
                    ((api.o4.SharedPreferencesAdapter) o0).$init(info, o1);
                    return o0;
                case 2:
                    info = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) info).$init();
                    throw (Throwable) info;
            }
        }
    }
}
