package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) */
public final class AppRulesFragment$t$a$a$a {
    /** Ljava/util/List; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object i;
    /** Ly4/b; */
    public Object j;
    /** LX4/a; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;LX4/a;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).e;
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                    i5 = ((api.h.AppsProvider$d) o5).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o6 = ((api.java.util.Map) o3).get(o5);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    ((api.java.util.Map) o3).put(o5, o6);
                case 4:
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    ((api.java.util.List) o6).add(o4);
                    block = 1; continue;
                case 5:
                    o2 = ((api.java.util.Map) o3).values();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = ((api.java.util.List) o7).size();
                    if (i7 <= i6) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o3).add(o5);
                    block = 6; continue;
                case 9:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = ((api.java.util.List) o7).size();
                    if (i7 != i6) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 10; continue;
                case 13:
                    o2 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i7 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o2).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 14:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i8 = 0;
                    o8 = null;
                    o7 = ((api.java.util.List) o7).get(i8);
                    o7 = bridge.Runtime.cast(o7, api.h.AppsProvider$d.class);
                    ((api.java.util.Collection) o2).add(o7);
                    block = 14; continue;
                case 16:
                    o4 = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) o4).$init(o3, o2);
                    o2 = ((api.e7.Tuples$n) o4).a();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o3 = ((api.e7.Tuples$n) o4).b();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).i;
                    o14 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).j;
                    o15 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).k;
                    o13 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).l;
                    o12 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o12).$init(i7);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 17:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 22; continue; }
                case 18:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o7 = api.f7.q.l0(o8);
                    o7 = bridge.Runtime.cast(o7, api.h.AppsProvider$d.class);
                    i7 = ((api.h.AppsProvider$d) o7).c();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o7 = ((api.java.util.Map) o13).get(o7);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Boolean.class);
                    if (o7 == null) { block = 20; continue; }
                case 19:
                    i7 = ((api.java.lang.Boolean) o7).booleanValue();
                    block = 21; continue;
                case 20:
                    i7 = i6;
                case 21:
                    o11 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.G(o4, o15, i7);
                    i16 = 2;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    o7 = o4;
                    o9 = o14;
                    o6 = o12;
                    i12 = i16;
                    o16 = o13;
                    o13 = o17;
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.p0(o7, o8, o9, o10, o11, i12, o13);
                    ((api.java.util.Collection) o6).add(o7);
                    o12 = o6;
                    o13 = o16;
                    i6 = 1;
                    block = 17; continue;
                case 22:
                    o6 = o12;
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$a) o2).$init();
                    o2 = api.f7.q.S0(o6, o2);
                    ((api.java.util.List) o1).addAll(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).i;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).j;
                    o13 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).k;
                    o14 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a) o0).l;
                    o15 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o15).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 23:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 28; continue; }
                case 24:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                    o12 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d.$allocate();
                    i8 = ((api.h.AppsProvider$d) o5).c();
                    o9 = ((api.h.AppsProvider$d) o5).a();
                    o10 = ((api.h.AppsProvider$d) o5).b();
                    i5 = ((api.h.AppsProvider$d) o5).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o5 = ((api.java.util.Map) o14).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    if (o5 == null) { block = 26; continue; }
                case 25:
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    block = 27; continue;
                case 26:
                    i5 = 1;
                case 27:
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.G(o2, o13, i5);
                    o6 = o12;
                    o7 = o2;
                    o11 = o4;
                    o0 = o12;
                    o12 = o5;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d) o6).$init(o7, i8, o9, o10, o11, o12);
                    ((api.java.util.Collection) o15).add(o0);
                    o0 = self;
                    block = 23; continue;
                case 28:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$b) o0).$init();
                    o0 = api.f7.q.S0(o15, o0);
                    ((api.java.util.List) o1).addAll(o0);
                    return;
            }
        }
    }
}
