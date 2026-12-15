package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) */
public final class ExtensionsFragment$l {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroid/widget/ImageView; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object k;
    /** Landroid/widget/ImageView; */
    public Object l;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object o;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o2 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).i;
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.V(o2, o3, arg1);
                    o2 = ((api.C5.OptionalHolder) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.ExtensionsViewModel$b.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).j;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    o5 = ((api.I2.ExtensionsViewModel$b) o2).a();
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.T(o4, o3, o5);
                case 4:
                    i3 = ((api.I2.ExtensionsViewModel$b) o2).e();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).k;
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    i4 = ((api.I2.ExtensionsViewModel$b) o2).d();
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$a.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).l;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$a) o5).$init(o6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).w(i4, o5);
                    block = 9; continue;
                case 7:
                    o3 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$d.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$d) o3).$init(o4);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).k;
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$b.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).l;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$b) o5).$init(o3, o6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o4).w(i1, o5);
                case 9:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).l;
                    if (o3 == null) { block = 15; continue; }
                case 10:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    i5 = ((api.I2.ExtensionsViewModel$b) o2).d();
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    i2 = ((api.I2.ExtensionsViewModel$b) o2).e();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    i2 = i0;
                    block = 14; continue;
                case 13:
                    i2 = i1;
                case 14:
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.S(o4, o3, i2);
                case 15:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.E(o2);
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    ((api.N4.RecyclerAssistant) o2).a();
                    return;
                case 17:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).m;
                    o4 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.U(o2, o3, arg1);
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.R(o2, arg1);
                    arg1 = api.h5.Animation.a;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).n;
                    o3 = "$progress";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).m;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).o;
                    i5 = 2;
                    o5 = new api.android.view.View[i5];
                    ((Object[]) o5)[i1] = o3;
                    ((Object[]) o5)[i0] = o4;
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$c.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).n;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$c) o0).$init(o1);
                    ((api.h5.Animation) arg1).n(o2, o5, o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
