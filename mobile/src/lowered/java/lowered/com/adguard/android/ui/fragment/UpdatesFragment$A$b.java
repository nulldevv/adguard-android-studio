package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$A$b) */
public final class UpdatesFragment$A$b {
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object e;
    /** Ljava/util/Map; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)Landroid/text/SpannableString; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).e;
                    i1 = api.e.l.tE;
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 3:
                    i2 = api.e.l.IE;
                    oA1 = api.com.adguard.android.ui.fragment.UpdatesFragment.H(o0, i1, o3, arg1, i2);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).e;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    i1 = api.e.b.H;
                    oA1 = api.g.StringExtenstions.c(oA1, o0, i1);
                    return oA1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$A$b) self).a(iA1);
        return arg1;
    }
}
