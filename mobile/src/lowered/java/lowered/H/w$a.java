package lowered.H;

/** H.w$a */
public final class w$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.H.w$a) self).$init();
        return;
    }

    /** b(LH/w$a;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.H.w$a) arg1).e(arg2, arg3);
        return arg1;
    }

    /** c(LH/w$a;LH/w;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.H.w$a) arg1).f(arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o1 = "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallBlockingStrategy.Companion.parseEnumOrDefault>";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                case 1:
                    try {
                        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
                        api.kotlin.jvm.internal.p.d(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg2 = arg1;
                case 3:
                    return arg2;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H.w$a) self).d(arg1);
        return arg1;
    }

    /** d(Lc4/a;)LH/w; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.c4.a) arg1).i();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = api.H.w$a$a.$allocate();
                    ((api.H.w$a$a) o1).$init(o0);
                    arg1 = ((api.c4.a) arg1).k(o0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.H.w.class);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.H.s.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.H.s) arg1).$init(o0);
                case 5:
                    return arg1;
                case 6:
                    arg1 = api.H.s.$allocate();
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                    ((api.H.s) arg1).$init(o0);
                    return arg1;
            }
        }
    }

    /** f(LH/w;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H.p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "blockedGloballyOnCellular";
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.q ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "blockedGloballyOnCellularWhenScreenTurnedOff";
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.s ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "blockedGloballyOnWifi";
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.t ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = "blockedGloballyOnWifiWhenScreenTurnedOff";
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.k ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = "blockedByAppRuleOnCellular";
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.l ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = "blockedByAppRuleOnCellularWhenScreenTurnedOff";
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.n ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = "blockedByAppRuleOnWifi";
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.o ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = "blockedByAppRuleOnWifiWhenScreenTurnedOff";
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = "blockedByAppRuleOnRoaming";
                    block = 20; continue;
                case 18:
                    iA1 = (arg1 instanceof api.H.r ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    arg1 = "blockedGloballyOnRoaming";
                case 20:
                    return arg1;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
