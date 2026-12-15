package lowered.t1;

/** LocalizationSettingsStorageImpl.kt (t1.I$c) */
public final class LocalizationSettingsStorageImpl$c {
    /** Lt1/I; */
    public Object e;

    /** <init>(Lt1/I;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.t1.LocalizationSettingsStorageImpl$c) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/Integer;Ljava/util/Map;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i1 = ((api.java.util.Map) arg2).size();
                    i1 = api.n6.L.d(i1);
                    ((api.java.util.LinkedHashMap) o0).$init(i1);
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "_";
                    o5 = "-";
                    i6 = 0;
                    o6 = null;
                    o2 = api.V7.o.E(o3, o4, o5, i6, i7, o8);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 1; continue;
                case 3:
                    arg2 = api.o1.LocalizationsStorageKey$f.$allocate();
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.o1.LocalizationsStorageKey$f) arg2).$init(iA1);
                    arg1 = ((api.t1.LocalizationSettingsStorageImpl$c) self).e;
                    o1 = api.t1.LocalizationSettingsStorageImpl.m(arg1);
                    o2 = api.t1.LocalizationSettingsStorageImpl$c$a.$allocate();
                    ((api.t1.LocalizationSettingsStorageImpl$c$a) o2).$init(arg1);
                    ((api.r3.PreferencesAdapter) o1).s(arg2, o0, o2);
                    arg1 = api.t1.LocalizationSettingsStorageImpl.n(arg1);
                    arg2 = ((api.o1.LocalizationsStorageKey$f) arg2).getValue();
                    ((api.java.util.Map) arg1).put(arg2, o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        ((api.t1.LocalizationSettingsStorageImpl$c) self).a(arg1, arg2);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
