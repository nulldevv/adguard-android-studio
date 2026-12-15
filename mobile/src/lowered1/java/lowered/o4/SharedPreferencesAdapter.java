package lowered.o4;

/** SharedPreferencesAdapter.kt (o4.e) */
public final class SharedPreferencesAdapter {
    /** Lo4/e$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Landroid/content/SharedPreferences; */
    public Object androidPrefs;
    /** Lkotlin/jvm/functions/Function1; */
    public Object storageChangedBlock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.SharedPreferencesAdapter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.SharedPreferencesAdapter$a) o0).$init(o1);
        api.o4.SharedPreferencesAdapter.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.o4.SharedPreferencesAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.o4.SharedPreferencesAdapter.d = o0;
        return;
    }

    /** <init>(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object androidPrefs, Object storageChangedBlock) throws Throwable {
        Object o0 = null;
        o0 = "androidPrefs";
        api.kotlin.jvm.internal.Intrinsics.g(androidPrefs, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.Intrinsics.g(storageChangedBlock, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o4.SharedPreferencesAdapter) self).androidPrefs = androidPrefs;
        ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock = storageChangedBlock;
        return;
    }

    /** <init>(Lo4/c$a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object info, Object storageChangedBlock) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.g(info, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.Intrinsics.g(storageChangedBlock, o0);
        o0 = ((api.o4.PreferencesInfo$a) info).a();
        info = ((api.o4.PreferencesInfo$a) info).b();
        i1 = 0;
        o1 = null;
        info = ((api.android.content.Context) o0).getSharedPreferences(info, i1);
        o0 = "getSharedPreferences(...)";
        api.kotlin.jvm.internal.Intrinsics.f(info, o0);
        ((api.o4.SharedPreferencesAdapter) self).$init$2(info, storageChangedBlock);
        return;
    }

    /** a(Le4/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object arg1, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        defaultValue = ((api.android.content.SharedPreferences) o1).getStringSet(o2, defaultValue);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting string set value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                case 6:
                    return defaultValue;
            }
        }
    }

    /** b(Le4/c;Ljava/lang/Long;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        l3 = ((api.java.lang.Long) arg2).longValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putLong(o2, l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving long value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object defaultValue, Object deserializer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "deserializer";
                    api.kotlin.jvm.internal.Intrinsics.g(deserializer, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.android.content.SharedPreferences) o1).getString(o2, o3);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o1);
                        arg1 = ((api.kotlin.jvm.functions.Function1) deserializer).invoke(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    defaultValue = arg1;
                    block = 10; continue;
                case 9:
                    deserializer = caughtError;
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting json value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, deserializer);
                case 10:
                    return defaultValue;
            }
        }
    }

    /** d(Le4/c;Lx5/e;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        iA2 = ((api.x5.Countable) arg2).getCode();
                        ((api.android.content.SharedPreferences$Editor) o1).putInt(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving enum value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object getStorageChangedBlock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.V.d();
                    o1 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o2 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.android.content.SharedPreferences) o2).getAll();
                        o2 = ((api.java.util.Map) o2).keySet();
                        o3 = api.java.util.ArrayList.$allocate();
                        i4 = 10;
                        i4 = api.f7.q.x(o2, i4);
                        ((api.java.util.ArrayList) o3).$init(i4);
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o5 = api.e4.StorageKeyImpl.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
                        ((api.e4.StorageKeyImpl) o5).$init(o4);
                        ((api.java.util.Collection) o3).add(o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.f7.q.d1(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o3 = "The error occurred while getting all keys";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 8:
                    return o0;
            }
        }
    }

    /** g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object self, Object arg1, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        if (defaultValue == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l3 = ((api.java.lang.Long) defaultValue).longValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        l3 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        l1 = ((api.android.content.SharedPreferences) o1).getLong(o2, l3);
                        defaultValue = api.java.lang.Long.valueOf(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting long value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                case 10:
                    return defaultValue;
            }
        }
    }

    /** h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object h(Object self, Object arg1, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        if (defaultValue == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.lang.Integer) defaultValue).intValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getInt(o2, i3);
                        defaultValue = api.java.lang.Integer.valueOf(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting int value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                case 10:
                    return defaultValue;
            }
        }
    }

    /** i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2, Object serializer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "serializer";
                    api.kotlin.jvm.internal.Intrinsics.g(serializer, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        i2 = 1;
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.kotlin.jvm.functions.Function1) serializer).invoke(arg2);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                        if (arg2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        serializer = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putString(serializer, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        if (i2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    serializer = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) serializer).$init();
                    o1 = "The error occurred while saving json value for key: ";
                    ((api.java.lang.StringBuilder) serializer).append(o1);
                    ((api.java.lang.StringBuilder) serializer).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) serializer).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 11:
                    return;
            }
        }
    }

    /** j(Le4/c;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putString(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving string value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.b(self, arg1, arg2);
        return arg1;
    }

    /** l(Le4/c;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        iA1 = ((api.android.content.SharedPreferences) o1).contains(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while checking existence for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** m(Le4/c;Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putBoolean(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving boolean value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** n(Le4/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        defaultValue = ((api.android.content.SharedPreferences) o1).getString(o2, defaultValue);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting string value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                case 6:
                    return defaultValue;
            }
        }
    }

    /** o(Le4/c;Ljava/util/Set;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putStringSet(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving string set value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** p(Le4/c;Lx5/e$a;)Lx5/e; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.a(self, arg1, arg2);
        return arg1;
    }

    /** q(Le4/c;Lx5/e$a;)Le4/a; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.c(self, arg1, arg2);
        return arg1;
    }

    /** r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e; */
    public static Object r(Object self, Object arg1, Object defaultValue, Object converter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "converter";
                    api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        if (defaultValue == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.x5.Countable) defaultValue).getCode();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        converter = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getInt(o2, i3);
                        o1 = api.java.lang.Integer.valueOf(i1);
                        converter = ((api.kotlin.jvm.functions.Function1) converter).invoke(o1);
                        converter = bridge.Runtime.cast(converter, api.x5.Countable.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (converter != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    defaultValue = converter;
                    block = 12; continue;
                case 11:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting enum value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, converter);
                case 12:
                    return defaultValue;
            }
        }
    }

    /** s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object s(Object self, Object arg1, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        i1 = ((api.o4.SharedPreferencesAdapter) self).l(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        if (defaultValue == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.lang.Boolean) defaultValue).booleanValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getBoolean(o2, i3);
                        defaultValue = api.java.lang.Boolean.valueOf(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting boolean value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(arg1, o1);
                case 10:
                    return defaultValue;
            }
        }
    }

    /** t(Le4/c;Ljava/lang/Integer;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.e7.Unit.a;
                    o0 = ((api.o4.SharedPreferencesAdapter) self).u();
                case 1:
                    try {
                        o1 = ((api.o4.SharedPreferencesAdapter) self).androidPrefs;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.e4.StorageKey) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.e4.StorageKey) arg1).getValue();
                        iA2 = ((api.java.lang.Integer) arg2).intValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putInt(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.o4.SharedPreferencesAdapter) self).storageChangedBlock;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving int value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** u()LC3/n; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o4.SharedPreferencesAdapter.d;
        return o0;
    }
}
