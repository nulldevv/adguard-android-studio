package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt (com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) */
public final class AboutAppFragment$e$a$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AboutAppViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment.E(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a.$allocate();
                    o3 = ((api.I2.AboutAppViewModel$a) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a) o2).$init(o3);
                    api.com.adguard.android.ui.fragment.preferences.AboutAppFragment.H(o1, o2);
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).i;
                    o3 = ((api.I2.AboutAppViewModel$a) o0).c();
                    o4 = ((api.I2.AboutAppViewModel$a) o0).a();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) o1).$init(o2, o3, o4);
                    o1 = api.f7.q.e(o1);
                    o0 = ((api.I2.AboutAppViewModel$a) o0).b();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.CatalogRow.class);
                    o5 = ((api.o2.CatalogRow) o4).a();
                    o6 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment.C(o2);
                    o4 = ((api.o2.CatalogRow) o4).b();
                    o4 = api.o2.EntityAdapter.a(o5, o6, o4);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 7:
                    o0 = api.f7.q.H0(o1, o3);
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }
}
