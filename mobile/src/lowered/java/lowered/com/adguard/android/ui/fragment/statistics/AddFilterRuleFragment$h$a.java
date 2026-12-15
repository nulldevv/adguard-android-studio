package lowered.com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) */
public final class AddFilterRuleFragment$h$a {
    /** LC5/c; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment; */
    public Object i;

    /** <init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).e;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AddFilterRuleViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) o0).getRuleType();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).i;
                    i1 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.z(o3, o1);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c) o2).$init(i1);
                    ((api.java.util.List) arg1).add(o2);
                    o1 = ((api.I2.AddFilterRuleViewModel$a) o0).getTemplates();
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i5 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.I2.AddFilterRuleViewModel$d.class);
                    o6 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d) o6).$init(o2, o5);
                    ((api.java.util.Collection) o3).add(o6);
                    block = 5; continue;
                case 7:
                    ((api.java.util.List) arg1).addAll(o3);
                    o0 = ((api.I2.AddFilterRuleViewModel$a) o0).getModifiers();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c.$allocate();
                    i2 = api.e.l.K0;
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c) o1).$init(i2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I2.AddFilterRuleViewModel$c.class);
                    o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b.$allocate();
                    o5 = api.C5.Holder.$allocate();
                    i6 = ((api.I2.AddFilterRuleViewModel$c) o3).c();
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.C5.Holder) o5).$init(o6);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b) o4).$init(o1, o3, o5);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 10; continue;
                case 12:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
