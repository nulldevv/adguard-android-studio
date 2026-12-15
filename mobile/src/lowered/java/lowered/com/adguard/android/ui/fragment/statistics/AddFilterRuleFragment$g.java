package lowered.com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) */
public final class AddFilterRuleFragment$g {
    /** Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment; */
    public Object e;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/f$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o3);
                    o3 = ((api.I2.AddFilterRuleViewModel$a) arg1).getRuleType();
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.A(o4);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o5 = ((api.I2.AddFilterRuleViewModel$a) arg1).getErrorType();
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    i5 = i2;
                    block = 7; continue;
                case 6:
                    i5 = i1;
                case 7:
                    ((api.android.view.View) o4).setEnabled(i5);
                case 8:
                    o4 = ((api.I2.AddFilterRuleViewModel$a) arg1).getRuleTextHolder();
                    o4 = ((api.C5.Holder) o4).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o5);
                    if (o5 == null) { block = 12; continue; }
                case 9:
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o5).getEditTextView();
                    if (o5 == null) { block = 12; continue; }
                case 10:
                    o5 = ((api.androidx.appcompat.widget.AppCompatEditText) o5).getText();
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o5 = ((api.java.lang.Object) o5).$toString();
                    block = 13; continue;
                case 12:
                    i5 = 0;
                    o5 = null;
                case 13:
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o4);
                    if (i5 != 0) { block = 23; continue; }
                case 14:
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o5);
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o6 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.D(o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o5).w(o6);
                case 16:
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o5);
                    if (o5 == null) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o5).setText(o4);
                case 18:
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o5);
                    if (o5 == null) { block = 21; continue; }
                case 19:
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o5).getEditTextView();
                    if (o5 == null) { block = 21; continue; }
                case 20:
                    i4 = ((api.java.lang.String) o4).length();
                    ((api.android.widget.EditText) o5).setSelection(i4);
                case 21:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o4);
                    if (o4 == null) { block = 23; continue; }
                case 22:
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.D(o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).k(o5);
                case 23:
                    o4 = ((api.I2.AddFilterRuleViewModel$a) arg1).getErrorType();
                    i5 = -1;
                    if (o4 != null) { block = 25; continue; }
                case 24:
                    i4 = i5;
                    block = 26; continue;
                case 25:
                    o6 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g$a.a;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o6)[i4];
                case 26:
                    if (i4 == i5) { block = 37; continue; }
                case 27:
                    if (i4 == i2) { block = 35; continue; }
                case 28:
                    if (i4 == i0) { block = 33; continue; }
                case 29:
                    i5 = 3;
                    if (i4 == i5) { block = 31; continue; }
                case 30:
                    block = 39; continue;
                case 31:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o4);
                    if (o4 == null) { block = 39; continue; }
                case 32:
                    i5 = api.e.l.E0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).y(i5, i2);
                    block = 39; continue;
                case 33:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o4);
                    if (o4 == null) { block = 39; continue; }
                case 34:
                    i5 = api.e.l.C0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).y(i5, i2);
                    block = 39; continue;
                case 35:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o4);
                    if (o4 == null) { block = 39; continue; }
                case 36:
                    i5 = api.e.l.D0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).y(i5, i2);
                    block = 39; continue;
                case 37:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.E(o4);
                    if (o4 == null) { block = 39; continue; }
                case 38:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).v();
                case 39:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.B(o4);
                    ((api.C5.WeakHolder) o4).b(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.G(arg1);
                    if (arg1 == null) { block = 41; continue; }
                case 40:
                    ((api.N4.RecyclerAssistant) arg1).a();
                    return;
                case 41:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.F(arg1);
                    if (arg1 == null) { block = 48; continue; }
                case 42:
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g$a.b;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    if (i3 == i2) { block = 46; continue; }
                case 43:
                    if (i3 != i0) { block = 45; continue; }
                case 44:
                    i3 = api.e.l.A0;
                    block = 47; continue;
                case 45:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 46:
                    i3 = api.e.l.B0;
                case 47:
                    ((api.android.widget.TextView) arg1).setText(i3);
                case 48:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o3 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.B(arg1);
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).i;
                    o5 = "$recycler";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o3 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.K(arg1, o3, o4);
                    api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.J(arg1, o3);
                    o4 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).j;
                    o5 = new api.android.view.View[i2];
                    ((Object[]) o5)[i1] = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.H(arg1);
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).e;
                    o3 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.A(o3);
                    o7 = new api.android.view.View[i0];
                    ((Object[]) o7)[i1] = arg1;
                    ((Object[]) o7)[i2] = o3;
                    i10 = 26;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    api.h5.Animation.r(o4, o5, i6, o7, i8, o9, i10, o11);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.AddFilterRuleViewModel$a.class);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
