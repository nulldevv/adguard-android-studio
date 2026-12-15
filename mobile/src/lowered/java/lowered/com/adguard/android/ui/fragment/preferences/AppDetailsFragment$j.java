package lowered.com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) */
public final class AppDetailsFragment$j {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object e;
    public boolean i;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) self).e;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) self).i;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.e.e.l2;
                    block = 4; continue;
                case 3:
                    arg1 = api.e.e.m2;
                case 4:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.p5.StartImage$a.a(o0, arg1, i3, i1, o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
