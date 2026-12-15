package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistAddItemFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) */
public final class TvDialogAllowlistAddItemFragment$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment; */
    public Object i;
    /** LB6/a; */
    public Object j;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).e;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).e;
                    ((api.java.lang.ref.WeakReference) o1).$init(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment.u(o2);
                    o0 = ((api.b2.TvDialogAllowlistAddItemViewModel) o2).c(o0);
                    o0 = ((api.p2.Future) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAllowlistViewModel$a.class);
                    o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 1;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i3 = 2;
                    if (i0 == i3) { block = 9; continue; }
                case 4:
                    i3 = 3;
                    if (i0 == i3) { block = 8; continue; }
                case 5:
                    i3 = 4;
                    if (i0 == i3) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    i3 = api.e.j.V2;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) o0).z(o1, i3, i2);
                    block = 11; continue;
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    i3 = api.e.j.W2;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) o0).z(o1, i3, i2);
                    block = 11; continue;
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    i3 = api.e.j.U2;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) o0).z(o1, i3, i2);
                    block = 11; continue;
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    i3 = api.e.j.V2;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) o0).z(o1, i3, i2);
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) self).j;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.i(o0, o1);
                case 11:
                    return;
            }
        }
    }
}
