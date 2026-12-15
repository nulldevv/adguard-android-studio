package lowered.com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt (com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) */
public final class AppLanguageFragment$e$a {
    /** LJ2/a$a; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment; */
    public Object i;

    /** <init>(LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).e;
                    o0 = ((api.J2.AppLanguageViewModel$a) o0).d();
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).i;
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a) self).e;
                    o9 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o9).$init(i1);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o10 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b.$allocate();
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o2).intValue();
                    o2 = ((api.J2.AppLanguageViewModel$a) o8).c();
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    o1 = o10;
                    o2 = o7;
                    o5 = o8;
                    ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b) o1).$init(o2, o3, i4, o5, i6);
                    ((api.java.util.Collection) o9).add(o10);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o9);
                    return;
            }
        }
    }
}
