package lowered.E1;

/** PlusSettingsStorageImpl.kt (E1.M) */
public final class PlusSettingsStorageImpl {
    /** Lo4/b; */
    public Object prefsAdapter;
    /** LX3/c; */
    public Object jsonSerializer;
    /** LN0/k; */
    public Object cachedState;

    /** <init>(Lo4/b;LX3/c;)V */
    public static void initialize(Object self, Object prefsAdapter, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(prefsAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.PlusSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.E1.PlusSettingsStorageImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** c(LE1/M;)LX3/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.E1.PlusSettingsStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** a(LN0/k;)V */
    public static void setCachedState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E1.PlusSettingsStorageImpl) self).d(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.E1.PlusSettingsStorageImpl) self).jsonSerializer;
                    o1 = ((api.X3.JsonSerializer) o1).c(arg1);
                    block = 6; continue;
                case 5:
                    o1 = o0;
                case 6:
                    o2 = ((api.E1.PlusSettingsStorageImpl) self).prefsAdapter;
                    o3 = api.z1.StorageKey.PlusCachedState;
                    o0 = ((api.o4.PreferencesAdapter) o2).n(o3, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.E1.PlusSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.E1.PlusSettingsStorageImpl$b.$allocate();
                    o2 = ((api.E1.PlusSettingsStorageImpl) self).jsonSerializer;
                    ((api.E1.PlusSettingsStorageImpl$b) o1).$init(o2);
                    ((api.o4.PreferencesAdapter) o0).i(o3, arg1, o1);
                    return;
            }
        }
    }

    /** b()LN0/k; */
    public static Object getCachedState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.PlusSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PlusCachedState;
        o2 = ((api.E1.PlusSettingsStorageImpl) self).cachedState;
        o3 = api.E1.PlusSettingsStorageImpl$a.$allocate();
        ((api.E1.PlusSettingsStorageImpl$a) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.N0.PlusState.class);
        return o0;
    }

    /** d(LN0/k;)LN0/k; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.PlusState$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i0 = (arg1 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i0 = (arg1 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = (arg1 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.N0.PlusState$d.e;
                    block = 22; continue;
                case 8:
                    i0 = (arg1 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.N0.PlusState$f.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$s.class);
                    arg1 = ((api.N0.PlusState$s) arg1).getExpirationDate();
                    ((api.N0.PlusState$f) o0).$init(arg1);
                case 10:
                    arg1 = o0;
                    block = 22; continue;
                case 11:
                    i0 = (arg1 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.N0.PlusState$f.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$f.class);
                    arg1 = ((api.N0.PlusState$f) arg1).a();
                    ((api.N0.PlusState$f) o0).$init(arg1);
                    block = 10; continue;
                case 13:
                    i0 = (arg1 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.N0.PlusState$e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$p.class);
                    arg1 = ((api.N0.PlusState$p) arg1).c();
                    ((api.N0.PlusState$e) o0).$init(arg1);
                    block = 10; continue;
                case 15:
                    i0 = (arg1 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.N0.PlusState$e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$o.class);
                    arg1 = ((api.N0.PlusState$o) arg1).c();
                    ((api.N0.PlusState$e) o0).$init(arg1);
                    block = 10; continue;
                case 17:
                    i0 = (arg1 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.N0.PlusState$e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$n.class);
                    arg1 = ((api.N0.PlusState$n) arg1).c();
                    ((api.N0.PlusState$e) o0).$init(arg1);
                    block = 10; continue;
                case 19:
                    i0 = (arg1 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.N0.PlusState$e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$e.class);
                    arg1 = ((api.N0.PlusState$e) arg1).a();
                    ((api.N0.PlusState$e) o0).$init(arg1);
                    block = 10; continue;
                case 21:
                    arg1 = api.N0.PlusState$t.e;
                case 22:
                    return arg1;
            }
        }
    }
}
