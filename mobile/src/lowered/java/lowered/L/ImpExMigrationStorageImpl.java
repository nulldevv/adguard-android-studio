package lowered.L;

/** ImpExMigrationStorageImpl.kt (L.m) */
public final class ImpExMigrationStorageImpl {
    /** Ll4/c; */
    public Object fsAdapter;
    /** Lm3/N; */
    public Object threading;
    /** Ll4/e; */
    public Object tempRootDir;
    /** Le4/f; */
    public Object systemCallConfiguration;
    /** Ljava/util/HashMap; */
    public Object preferencesMap;

    /** <init>(Ll4/c;Lm3/N;)V */
    public static void initialize(Object self, Object fsAdapter, Object threading) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L.ImpExMigrationStorageImpl) self).fsAdapter = fsAdapter;
        ((api.L.ImpExMigrationStorageImpl) self).threading = threading;
        fsAdapter = ((api.l4.FileSystemAdapter) fsAdapter).s();
        l0 = api.java.lang.System.currentTimeMillis();
        threading = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) threading).$init();
        o2 = "impex_space_";
        ((api.java.lang.StringBuilder) threading).append(o2);
        ((api.java.lang.StringBuilder) threading).append(l0);
        threading = ((api.java.lang.StringBuilder) threading).$toString();
        fsAdapter = ((api.l4.Url) fsAdapter).b(threading);
        ((api.L.ImpExMigrationStorageImpl) self).tempRootDir = fsAdapter;
        fsAdapter = api.e4.SystemCallConfiguration.$allocate();
        ((api.e4.SystemCallConfiguration) fsAdapter).$init();
        ((api.L.ImpExMigrationStorageImpl) self).systemCallConfiguration = fsAdapter;
        fsAdapter = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) fsAdapter).$init();
        ((api.L.ImpExMigrationStorageImpl) self).preferencesMap = fsAdapter;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.ImpExMigrationStorageImpl) self).systemCallConfiguration;
                    o0 = ((api.e4.SystemCallConfiguration) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.t7.Functions$a.class);
                    ((api.t7.Functions$a) o1).invoke();
                    block = 1; continue;
                case 3:
                    o0 = ((api.L.ImpExMigrationStorageImpl) self).fsAdapter;
                    o1 = ((api.L.ImpExMigrationStorageImpl) self).tempRootDir;
                    ((api.l4.FileSystemAdapter) o0).m(o1);
                    return;
            }
        }
    }

    /** b()Lr0/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.O.ImpExAppMigrationAdapterFactory.$allocate();
        o1 = ((api.L.ImpExMigrationStorageImpl) self).tempRootDir;
        o2 = ((api.L.ImpExMigrationStorageImpl) self).systemCallConfiguration;
        o3 = ((api.L.ImpExMigrationStorageImpl) self).preferencesMap;
        o4 = ((api.L.ImpExMigrationStorageImpl) self).fsAdapter;
        o5 = ((api.L.ImpExMigrationStorageImpl) self).threading;
        o0 = o6;
        ((api.O.ImpExAppMigrationAdapterFactory) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }
}
