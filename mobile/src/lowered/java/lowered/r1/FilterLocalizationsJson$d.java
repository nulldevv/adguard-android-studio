package lowered.r1;

/** FilterLocalizationsJson.kt (r1.a$d) */
public final class FilterLocalizationsJson$d {
    /** Lr1/a; */
    public Object e;

    /** <init>(Lr1/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.r1.FilterLocalizationsJson$d) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filtersView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.r1.FilterLocalizationsJson$d) self).e;
                    o0 = ((api.r1.FilterLocalizationsJson) o0).getFilters();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o2 = api.java.lang.String.valueOf(i2);
                    o3 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o3).$init(o1);
                    ((api.c4.SerializedJsonView) arg1).c(o2, o3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.SerializedJsonView.class);
        ((api.r1.FilterLocalizationsJson$d) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
