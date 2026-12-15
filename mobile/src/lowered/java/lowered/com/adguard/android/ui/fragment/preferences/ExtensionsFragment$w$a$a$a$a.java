package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) */
public final class ExtensionsFragment$w$a$a$a$a {
    /** Ljava/util/Set; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object k;

    /** <init>(Ljava/util/Set;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/G;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).j;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a) self).k;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.class);
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b.$allocate();
                    o6 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.Y(o1, o4);
                    o7 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$a) o7).$init(o2);
                    o8 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$b) o8).$init(o2, o3);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b) o5).$init(o6, o7, o4, o8);
                    ((api.java.util.List) arg1).add(o5);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
