package lowered.C0;

/** Adaptation_N95.kt (C0.a) */
public final class Adaptation_N95 {
    /** Landroid/content/Context; */
    public Object context;

    /** <init>(Ln4/g;Landroid/content/Context;)V */
    public static void initialize(Object self, Object adapterFactory, Object context) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.g(adapterFactory, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.n4.Adaptation) self).$init(adapterFactory);
        ((api.C0.Adaptation_N95) self).context = context;
        return;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        ((api.C0.Adaptation_N95) self).d();
        o0 = api.n4.AdaptationResult$a.a;
        return o0;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o4.PreferencesInfo$a.$allocate();
                    o1 = "base";
                    o2 = ((api.C0.Adaptation_N95) self).context;
                    ((api.o4.PreferencesInfo$a) o0).$init(o1, o2);
                    o1 = ((api.n4.Adaptation) self).getAdapterFactory();
                    o0 = ((api.n4.AdapterFactory) o1).e(o0);
                    o1 = api.e4.StorageKeyImpl.$allocate();
                    o2 = "ad_blocking_enabled";
                    ((api.e4.StorageKeyImpl) o1).$init(o2);
                    o2 = api.java.lang.Boolean.TRUE;
                    o1 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
                    i3 = 1;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    block = 3; continue;
                case 2:
                    i1 = i3;
                case 3:
                    o4 = api.e4.StorageKeyImpl.$allocate();
                    o5 = "allow_list_enabled";
                    ((api.e4.StorageKeyImpl) o4).$init(o5);
                    o4 = ((api.o4.PreferencesAdapter) o0).s(o4, o2);
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    block = 6; continue;
                case 5:
                    i4 = i3;
                case 6:
                    o6 = api.e4.StorageKeyImpl.$allocate();
                    o7 = "user_filter_enabled";
                    ((api.e4.StorageKeyImpl) o6).$init(o7);
                    o2 = ((api.o4.PreferencesAdapter) o0).s(o6, o2);
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    block = 9; continue;
                case 8:
                    i2 = i3;
                case 9:
                    o6 = api.e4.StorageKeyImpl.$allocate();
                    ((api.e4.StorageKeyImpl) o6).$init(o5);
                    i5 = 0;
                    o5 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    i4 = i3;
                    block = 13; continue;
                case 12:
                    i4 = i5;
                case 13:
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    ((api.o4.PreferencesAdapter) o0).m(o6, o4);
                    o4 = api.e4.StorageKeyImpl.$allocate();
                    ((api.e4.StorageKeyImpl) o4).$init(o7);
                    if (i1 == 0) { block = 16; continue; }
                case 14:
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i3 = i5;
                case 17:
                    o1 = api.java.lang.Boolean.valueOf(i3);
                    ((api.o4.PreferencesAdapter) o0).m(o4, o1);
                    return;
            }
        }
    }
}
