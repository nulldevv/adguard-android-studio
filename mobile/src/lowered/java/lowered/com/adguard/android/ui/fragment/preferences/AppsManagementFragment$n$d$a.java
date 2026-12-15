package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) */
public final class AppsManagementFragment$n$d$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** LD4/j; */
    public Object j;
    /** Ly4/p; */
    public Object k;
    public int l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/util/List;LD4/j;Ly4/p;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).invoke();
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.S(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).i;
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
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    i3 = ((api.h.AppsProvider$d) o3).c();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    i1 = 1;
                    ((api.I2.AppsManagementViewModel) o0).s(o2, i1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).j;
                    ((api.D4.DialogProgressAnimation$j) o0).stop();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).k;
                    ((api.y4.DialogInterface) o0).dismiss();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.M();
                    o2 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a$a.$allocate();
                    i3 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a) self).l;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a$a) o2).$init(i3);
                    api.v3.FragmentExtensions$s.a(o0, o1, o2);
                    return;
            }
        }
    }
}
