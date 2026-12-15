package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) */
public final class AllowListFragment$d {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Ly4/b; */
    public Object k;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;Ly4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).e;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).e;
                    ((api.java.lang.ref.WeakReference) o1).$init(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(o2);
                    o2 = ((api.I2.AllowListViewModel) o2).h(o0);
                    o2 = ((api.m3.Future) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.I2.AllowListViewModel$a.class);
                    o3 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d$a.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o3)[i2];
                    i3 = 1;
                    if (i2 == i3) { block = 10; continue; }
                case 3:
                    i0 = 2;
                    if (i2 == i0) { block = 9; continue; }
                case 4:
                    i0 = 3;
                    if (i2 == i0) { block = 8; continue; }
                case 5:
                    i0 = 4;
                    if (i2 == i0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    i2 = api.e.l.m1;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o0).W(o1, i2, i3);
                    block = 13; continue;
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    i2 = api.e.l.n1;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o0).W(o1, i2, i3);
                    block = 13; continue;
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    i2 = api.e.l.o1;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o0).W(o1, i2, i3);
                    block = 13; continue;
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    i2 = api.e.l.m1;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o0).W(o1, i2, i3);
                    block = 13; continue;
                case 10:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).j;
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).i;
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.F(o0);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.N4.RecyclerAssistant) o0).a();
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) self).k;
                    ((api.y4.DialogInterface) o0).dismiss();
                case 13:
                    return;
            }
        }
    }
}
