package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) */
public final class ExtensionsFragment$o$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.ExtensionsViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o0 = ((api.I2.ExtensionsViewModel$b) o0).f();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.o2.CatalogRow.class);
                    o4 = ((api.o2.CatalogRow) o3).a();
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.F(o1);
                    o3 = ((api.o2.CatalogRow) o3).b();
                    o3 = api.o2.EntityAdapter.a(o4, o5, o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 5:
                    o0 = api.x3.CollectionExtensions.b(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e) o0).$init(o1);
                    o0 = api.f7.V.c(o0);
                case 8:
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }
}
