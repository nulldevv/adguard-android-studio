package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) */
public final class FirewallRuleDetailsFragment$A$c {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.O(o3);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o3).c();
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) o3).$init(o4, o2);
                    i4 = (o2 instanceof api.I2.FirewallRuleDetailsViewModel$c$b ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o1, i2, o5, i3, o5);
                    block = 24; continue;
                case 6:
                    i4 = (o2 instanceof api.I2.FirewallRuleDetailsViewModel$c$c ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o5 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    i4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.R(o4, o5);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o6 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    i5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.Q(o5, o6);
                    o13 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i8 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.I2.FirewallRuleDetailsViewModel$c$c.class);
                    o9 = ((api.I2.FirewallRuleDetailsViewModel$c$c) o6).p();
                    o10 = ((api.I2.FirewallRuleDetailsViewModel$c$c) o6).r();
                    o11 = ((api.I2.FirewallRuleDetailsViewModel$c$c) o6).q();
                    o12 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).a();
                    o6 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) o6).$init(o7, i8, o9, o10, o11, o12);
                    ((api.java.util.List) o1).add(o13);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i7 = api.e.l.a9;
                    i8 = api.e.l.Z8;
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) o3).$init(o6, i7, o8, i4);
                    ((api.java.util.List) o1).add(o3);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n) o3).$init(o4);
                    ((api.java.util.List) o1).add(o3);
                case 9:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o6 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.G(o3, i4, o6, o2);
                    ((api.java.util.List) o1).addAll(o3);
                    if (i5 != 0) { block = 11; continue; }
                case 10:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i8 = api.e.l.e9;
                    i11 = 6;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = o3;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) o6).$init(o7, i8, o9, i10, i11, o12);
                    ((api.java.util.List) o1).add(o3);
                case 11:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o2 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.H(o3, i4, o2);
                    ((api.java.util.List) o1).addAll(o2);
                    block = 24; continue;
                case 12:
                    i4 = (o2 instanceof api.I2.FirewallRuleDetailsViewModel$c$a ? 1 : 0);
                    if (i4 == 0) { block = 24; continue; }
                case 13:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o6 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    i4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.R(o4, o6);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o7 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    i6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.Q(o6, o7);
                    o13 = api.C5.OptionalHolder.$allocate();
                    i7 = 1;
                    ((api.C5.OptionalHolder) o13).$init(o5, i7, o5);
                    i5 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o7 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o7 = ((api.androidx.fragment.app.Fragment) o7).getContext();
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.I2.FirewallRuleDetailsViewModel$c$a.class);
                    o9 = ((api.I2.FirewallRuleDetailsViewModel$c$a) o8).q();
                    o10 = api.java.util.ArrayList.$allocate();
                    i11 = 10;
                    i12 = api.f7.q.x(o9, i11);
                    ((api.java.util.ArrayList) o10).$init(i12);
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 14:
                    i12 = ((api.java.util.Iterator) o9).hasNext();
                    if (i12 == 0) { block = 16; continue; }
                case 15:
                    o12 = ((api.java.util.Iterator) o9).next();
                    o12 = bridge.Runtime.cast(o12, api.e7.Tuples$n.class);
                    o12 = ((api.e7.Tuples$n) o12).d();
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    ((api.java.util.Collection) o10).add(o12);
                    block = 14; continue;
                case 16:
                    o19 = api.g.AppExtensions.b(i5, o7, o10);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i.$allocate();
                    o15 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i16 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o17 = ((api.I2.FirewallRuleDetailsViewModel$c$a) o8).p();
                    o7 = ((api.I2.FirewallRuleDetailsViewModel$c$a) o8).q();
                    o7 = api.f7.q.l0(o7);
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o7).c();
                    o18 = o7;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o20 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).a();
                    o14 = o5;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i) o14).$init(o15, i16, o17, o18, o19, o20);
                    ((api.java.util.List) o1).add(o5);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o5 = ((api.I2.FirewallRuleDetailsViewModel$c$a) o8).q();
                    o14 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    o15 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o5, i11);
                    ((api.java.util.ArrayList) o15).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 17:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 19; continue; }
                case 18:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o12 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l.$allocate();
                    o8 = ((api.e7.Tuples$n) o7).c();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o7 = ((api.e7.Tuples$n) o7).d();
                    o10 = o7;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o16 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).a();
                    o7 = o12;
                    o8 = o14;
                    o11 = o13;
                    o17 = o5;
                    o5 = o12;
                    o12 = o16;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l) o7).$init(o8, o9, o10, o11, o12);
                    ((api.java.util.Collection) o15).add(o5);
                    o5 = o17;
                    block = 17; continue;
                case 19:
                    o5 = api.C5.Holder.$allocate();
                    o7 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o5).$init(o7);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) o7).$init(o3, o15, o5);
                    ((api.C5.OptionalHolder) o13).e(o7);
                    ((api.java.util.List) o1).add(o7);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i7 = api.e.l.a9;
                    i8 = api.e.l.Z8;
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) o3).$init(o5, i7, o8, i4);
                    ((api.java.util.List) o1).add(o3);
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n) o3).$init(o4);
                    ((api.java.util.List) o1).add(o3);
                case 21:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o5 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.G(o3, i4, o5, o2);
                    ((api.java.util.List) o1).addAll(o3);
                    if (i6 != 0) { block = 23; continue; }
                case 22:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i9 = api.e.l.e9;
                    i12 = 6;
                    i13 = 0;
                    o13 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o7 = o3;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) o7).$init(o8, i9, o10, i11, i12, o13);
                    ((api.java.util.List) o1).add(o3);
                case 23:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c) o0).i;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).n();
                    o2 = ((api.I2.FirewallRuleDetailsViewModel$c) o2).b();
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.H(o3, i4, o2);
                    ((api.java.util.List) o1).addAll(o2);
                case 24:
                    return;
            }
        }
    }
}
