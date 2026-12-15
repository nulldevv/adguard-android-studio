package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$w) */
public final class HomeFragment$w {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$w) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/G$e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$w) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.J(o0);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i1 = api.e.e.c3;
                    block = 4; continue;
                case 3:
                    i1 = api.e.e.b3;
                case 4:
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                case 5:
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$w) self).e;
                    i1 = ((api.I2.HomeViewModel$e) arg1).a();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.I2.HomeViewModel$e) arg1).b();
                    api.com.adguard.android.ui.fragment.HomeFragment.V(o0, arg1);
                case 8:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$e.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$w) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
