package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a) */
public final class AppRulesFragment$t$a$a$c$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$c$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a) o0).$init();
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterWithNormalizedQuery";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e.class);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e) arg1).j();
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(arg1, i3);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f.class);
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f) o3).j();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f) o3).k();
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 2; continue;
                case 4:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o0).c();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    i3 = api.N8.o.N(o3, arg2, i2);
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.e7.Tuples$n) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
                    i0 = api.N8.o.N(o0, arg2, i2);
                    if (i0 == 0) { block = 7; continue; }
                case 10:
                    i1 = i2;
                    block = 15; continue;
                case 11:
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d.class);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d) arg1).j();
                    i0 = api.N8.o.N(o0, arg2, i2);
                    if (i0 != 0) { block = 10; continue; }
                case 13:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d) arg1).k();
                    iA1 = api.N8.o.N(arg1, arg2, i2);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 10; continue;
                case 15:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a) self).a(arg1, arg2);
        return arg1;
    }
}
