package lowered.s0;

/** Adaptation_N100.kt (s0.a) */
public final class Adaptation_N100 {
    /** Ls0/a$a; */
    public static Object f;
    /** Le4/d; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s0.Adaptation_N100$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s0.Adaptation_N100$a) o0).$init(o1);
        api.s0.Adaptation_N100.f = o0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        o1 = "hidden_home_cards";
        ((api.e4.StorageKeyImpl) o0).$init(o1);
        api.s0.Adaptation_N100.g = o0;
        return;
    }

    /** <init>(Ln4/g;Landroid/content/Context;LX3/c;)V */
    public static void initialize(Object self, Object adapterFactory, Object context, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.g(adapterFactory, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.n4.Adaptation) self).$init(adapterFactory);
        ((api.s0.Adaptation_N100) self).context = context;
        ((api.s0.Adaptation_N100) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** d(Ls0/a;)LX3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.s0.Adaptation_N100) arg1).jsonSerializer;
        return arg1;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.Adaptation) self).getAdapterFactory();
                    o1 = api.o4.PreferencesInfo$a.$allocate();
                    o2 = "base";
                    o3 = ((api.s0.Adaptation_N100) self).context;
                    ((api.o4.PreferencesInfo$a) o1).$init(o2, o3);
                    o0 = ((api.n4.AdapterFactory) o0).e(o1);
                    o1 = api.s0.Adaptation_N100.g;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n4.AdaptationResult$a.a;
                    return o0;
                case 2:
                    o2 = ((api.s0.Adaptation_N100) self).jsonSerializer;
                    o3 = api.s0.Adaptation_N100$c.e;
                    o1 = ((api.X3.JsonSerializer) o2).a(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = api.n4.AdaptationResult$c.$allocate();
                    o1 = "The stored hidden home cards cannot be read";
                    ((api.n4.AdaptationResult$c) o0).$init(o1);
                    return o0;
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    i6 = 5;
                    if (i5 != i6) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 5; continue;
                case 9:
                    i3 = ((api.java.util.List) o2).size();
                    i1 = ((api.java.util.List) o1).size();
                    if (i3 != i1) { block = 11; continue; }
                case 10:
                    o0 = api.n4.AdaptationResult$a.a;
                    return o0;
                case 11:
                    o1 = api.s0.Adaptation_N100.g;
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o3 = api.s0.Adaptation_N100$b.$allocate();
                    ((api.s0.Adaptation_N100$b) o3).$init(self);
                    ((api.o4.PreferencesAdapter) o0).i(o1, o2, o3);
                    o0 = api.n4.AdaptationResult$a.a;
                    return o0;
            }
        }
    }
}
