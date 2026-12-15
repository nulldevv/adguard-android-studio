package lowered.F;

/** FirewallStrategies.kt (F.w$a) */
public final class FirewallStrategies$a$w$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.F.FirewallStrategies$a$w$a) self).$init();
        return;
    }

    /** b(LF/w$a;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$w$a) arg1).e(arg2, arg3);
        return arg1;
    }

    /** c(LF/w$a;LF/w;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$w$a) arg1).f(arg2);
        return arg1;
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
                    o1 = "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallBlockingStrategy.Companion.parseEnumOrDefault>";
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

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallStrategies$a$w$a) self).d(arg1);
        return arg1;
    }

    /** d(Lf3/a;)LF/w; */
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
                    o1 = api.F.FirewallStrategies$a$a$w$a$a.$allocate();
                    ((api.F.FirewallStrategies$a$a$w$a$a) o1).$init(o0);
                    view = ((api.f3.DeserializedJsonView) view).k(o0, o1);
                    view = bridge.Runtime.cast(view, api.F.FirewallStrategies$w.class);
                    if (view != null) { block = 5; continue; }
                case 4:
                    view = api.F.FirewallStrategies$s.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.F.FirewallStrategies$s) view).$init(o0);
                case 5:
                    return view;
                case 6:
                    view = api.F.FirewallStrategies$s.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.F.FirewallStrategies$s) view).$init(o0);
                    return view;
            }
        }
    }

    /** f(LF/w;)Ljava/lang/String; */
    public static Object f(Object self, Object strategy) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (strategy instanceof api.F.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    strategy = "blockedGloballyOnCellular";
                    block = 20; continue;
                case 2:
                    i0 = (strategy instanceof api.F.FirewallStrategies$q ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    strategy = "blockedGloballyOnCellularWhenScreenTurnedOff";
                    block = 20; continue;
                case 4:
                    i0 = (strategy instanceof api.F.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    strategy = "blockedGloballyOnWifi";
                    block = 20; continue;
                case 6:
                    i0 = (strategy instanceof api.F.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    strategy = "blockedGloballyOnWifiWhenScreenTurnedOff";
                    block = 20; continue;
                case 8:
                    i0 = (strategy instanceof api.F.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    strategy = "blockedByAppRuleOnCellular";
                    block = 20; continue;
                case 10:
                    i0 = (strategy instanceof api.F.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    strategy = "blockedByAppRuleOnCellularWhenScreenTurnedOff";
                    block = 20; continue;
                case 12:
                    i0 = (strategy instanceof api.F.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    strategy = "blockedByAppRuleOnWifi";
                    block = 20; continue;
                case 14:
                    i0 = (strategy instanceof api.F.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    strategy = "blockedByAppRuleOnWifiWhenScreenTurnedOff";
                    block = 20; continue;
                case 16:
                    i0 = (strategy instanceof api.F.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    strategy = "blockedByAppRuleOnRoaming";
                    block = 20; continue;
                case 18:
                    iA1 = (strategy instanceof api.F.FirewallStrategies$r ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    strategy = "blockedGloballyOnRoaming";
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
