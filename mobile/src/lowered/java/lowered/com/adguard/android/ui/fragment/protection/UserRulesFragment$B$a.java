package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) */
public final class UserRulesFragment$B$a {
    /** LC5/b; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object j;
    /** LN4/J; */
    public Object k;

    /** <init>(LC5/b;Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/J;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.X2.UserRulesViewModel$d.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).i;
                    i2 = api.e.f.z9;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    i2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.M(o2, o0);
                    ((api.android.widget.TextView) o1).setText(i2);
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).i;
                    i2 = api.e.f.m9;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    i2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.K(o2, o0);
                    ((api.android.widget.TextView) o1).setText(i2);
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).i;
                    i2 = api.e.f.i7;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.U(o2, o1, o0);
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).i;
                    i2 = api.e.f.A6;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (o1 == null) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).e;
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.X(o2, o1, o0);
                    o4 = ((api.X2.UserRulesViewModel$d) o0).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.h(o1, o4);
                    i4 = ((api.X2.UserRulesViewModel$d) o0).getUserFiltersEnabled();
                    o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$a) o5).$init(o0, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o1).w(i4, o5);
                    o2 = ((api.C5.OptionalHolder) o3).a();
                    o2 = bridge.Runtime.cast(o2, api.X2.UserRulesViewModel$d.class);
                    i3 = (o2 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o2 = bridge.Runtime.cast(o2, api.X2.UserRulesViewModel$d$a.class);
                    o2 = ((api.X2.UserRulesViewModel$d) o2).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.h(o1, o2);
                case 11:
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$a) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.X2.UserRulesViewModel$d) o0).getAllRules();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d.$allocate();
                    o6 = ((api.X2.UserRulesViewModel$d) o0).getDisabledRules();
                    i6 = ((api.java.util.List) o6).contains(o4);
                    i6 = i6 ^ 1;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) o5).$init(o2, o0, o4, i6);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 12; continue;
                case 14:
                    ((api.java.util.List) arg1).addAll(o3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).k;
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$b.e;
                    ((api.N4.AbstractRecyclerPackager) arg1).q(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).k;
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c) o1).$init(o2, o0);
                    ((api.N4.AbstractRecyclerPackager) arg1).v(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.J(arg1);
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a) self).j;
                    o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d) o2).$init(o1);
                    ((api.N4.AbstractRecyclerPackager) o0).z(arg1, o2);
                case 16:
                    return;
            }
        }
    }
}
