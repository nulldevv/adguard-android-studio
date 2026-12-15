package lowered.com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) */
public final class DeveloperToolsFragment$g$b {
    /** Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment; */
    public Object e;
    /** LI2/s$b; */
    public Object i;
    public boolean j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LI2/s$b;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).i;
                    o1 = ((api.I2.DeveloperToolsViewModel$b) o1).getAnnoyances();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.I2.DeveloperToolsViewModel) o0).o(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(o0);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b) self).j;
                    ((api.I2.DeveloperToolsViewModel) o0).p(i1);
                    return;
            }
        }
    }
}
