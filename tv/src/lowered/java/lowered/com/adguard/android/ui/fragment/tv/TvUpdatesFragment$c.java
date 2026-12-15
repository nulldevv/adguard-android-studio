package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) */
public final class TvUpdatesFragment$c {
    /** [Landroid/view/View; */
    public Object[] e;
    /** Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** LB6/a; */
    public Object k;

    /** <init>([Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).i;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.s(o1, o4);
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).j;
                    api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.u(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) self).k;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.B6.Functions$a) o0).invoke();
                case 7:
                    return;
            }
        }
    }
}
