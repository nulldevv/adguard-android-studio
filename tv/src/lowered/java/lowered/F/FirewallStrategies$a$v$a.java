package lowered.F;

/** FirewallStrategies.kt (F.v$a) */
public final class FirewallStrategies$a$v$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.F.FirewallStrategies$a$v$a) self).$init();
        return;
    }

    /** b(LF/v$a;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$v$a) arg1).e(arg2, arg3);
        return arg1;
    }

    /** c(LF/v$a;LF/v;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$v$a) arg1).f(arg2);
        return arg1;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$v$a) self).d(arg1);
        return arg1;
    }

    /** d(Lf3/a;)LF/v; */
    public static Object d(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.f3.DeserializedJsonView) view).i();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = api.F.FirewallStrategies$a$a$v$a$a.$allocate();
                    ((api.F.FirewallStrategies$a$a$v$a$a) o1).$init(o0);
                    view = ((api.f3.DeserializedJsonView) view).k(o0, o1);
                    view = bridge.Runtime.cast(view, api.F.FirewallStrategies$v.class);
                    if (view != null) { block = 5; continue; }
                case 4:
                    view = api.F.FirewallStrategies$i.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.F.FirewallStrategies$i) view).$init(o0);
                case 5:
                    return view;
                case 6:
                    view = api.F.FirewallStrategies$i.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.F.FirewallStrategies$i) view).$init(o0);
                    return view;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum; */
    public static Object e(Object self, Object name, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o1 = "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallAllowingStrategy.Companion.parseEnumOrDefault>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                case 1:
                    try {
                        name = api.java.lang.Enum.valueOf(o0, name);
                        api.kotlin.jvm.internal.Intrinsics.c(name);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg2 = name;
                case 3:
                    return arg2;
            }
        }
    }

    /** f(LF/v;)Ljava/lang/String; */
    public static Object f(Object self, Object strategy) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (strategy instanceof api.F.FirewallStrategies$i ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    strategy = "allowedGloballyOnWifi";
                    block = 20; continue;
                case 2:
                    i0 = (strategy instanceof api.F.FirewallStrategies$j ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    strategy = "allowedGloballyOnWifiWhenScreenIsOff";
                    block = 20; continue;
                case 4:
                    i0 = (strategy instanceof api.F.FirewallStrategies$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    strategy = "allowedGloballyOnCellular";
                    block = 20; continue;
                case 6:
                    i0 = (strategy instanceof api.F.FirewallStrategies$g ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    strategy = "allowedGloballyOnCellularWhenScreenIsOff";
                    block = 20; continue;
                case 8:
                    i0 = (strategy instanceof api.F.FirewallStrategies$d ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    strategy = "allowedByAppRuleOnWifi";
                    block = 20; continue;
                case 10:
                    i0 = (strategy instanceof api.F.FirewallStrategies$e ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    strategy = "allowedByAppRuleOnWifiWhenScreenIsOff";
                    block = 20; continue;
                case 12:
                    i0 = (strategy instanceof api.F.FirewallStrategies$a ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    strategy = "allowedByAppRuleOnCellular";
                    block = 20; continue;
                case 14:
                    i0 = (strategy instanceof api.F.FirewallStrategies$b ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    strategy = "allowedByAppRuleOnCellularWhenScreenIsOff";
                    block = 20; continue;
                case 16:
                    i0 = (strategy instanceof api.F.FirewallStrategies$c ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    strategy = "allowedByAppRuleOnRoaming";
                    block = 20; continue;
                case 18:
                    iA1 = (strategy instanceof api.F.FirewallStrategies$h ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    strategy = "allowedGloballyOnRoaming";
                case 20:
                    return strategy;
                case 21:
                    strategy = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) strategy).$init();
                    throw (Throwable) strategy;
            }
        }
    }
}
