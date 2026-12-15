package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) */
public final class ExtensionDetailsFragment$k {
    /** Landroid/view/View; */
    public Object e;
    /** LI2/u$a; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment; */
    public Object j;
    /** LC5/b; */
    public Object k;

    /** <init>(Landroid/view/View;LI2/u$a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).e;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.h6;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).i;
                    o2 = ((api.I2.ExtensionDetailsViewModel$a) o2).getExtension();
                    o2 = ((api.C.Extension) o2).d();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).j;
                    o3 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.F(o3);
                    o2 = ((api.C.ExtensionMeta) o2).g(o3);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o2 = o0;
                    block = 4; continue;
                case 3:
                    i3 = 1;
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    o0 = ((api.android.content.Context) o0).getString(i1, o2);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                    block = 2; continue;
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.A2.TransitiveWarningBundle.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).e;
                    o1 = ((api.android.view.View) o1).getContext();
                    i3 = api.e.l.g6;
                    o3 = ((api.android.content.Context) o1).getText(i3);
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).j;
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).i;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).e;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$a) o4).$init(o1, o5, o6, o7);
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$b.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).j;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$b) o5).$init(o1);
                    o6 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$c.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).k;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$c) o6).$init(o1);
                    i12 = 992;
                    i13 = 0;
                    o13 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = o0;
                    ((api.A2.TransitiveWarningBundle) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, i10, i11, i12, o13);
                    o0 = api.f7.q.e(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).j;
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) self).e;
                    ((api.A2.TransitiveWarningHandler) o2).$init(o3, o0);
                    api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.H(o1, o2);
                    return;
            }
        }
    }
}
