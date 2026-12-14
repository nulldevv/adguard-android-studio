package z2;

/** PrivateDnsConflictEvaluator.kt */
public final class d {
    public static final z2.d a;

    static {
        z2.d item = new z2.d();
        a = item;
    }

    public d() {}

    public final z2.c a(z2.j state, boolean flag, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        if (flag2) {
            if (flag) {
                boolean flag4 = state instanceof z2.j$a;
                if (!flag4) {
                    z2.c$b item = new z2.c$b(state);
                    return item;
                }
                z2.c$c item2 = new z2.c$c("Private DNS is disabled");
                return item2;
            }
            if (flag3) {
                boolean flag5 = state instanceof z2.j$a;
                if (!flag5) {
                    z2.c$b item3 = new z2.c$b(state);
                    return item3;
                }
                z2.c$c item4 = new z2.c$c("Private DNS is disabled");
                return item4;
            }
            z2.c$c item5 = new z2.c$c("DNS protection is not running");
            return item5;
        }
        z2.c$c item6 = new z2.c$c("Routing mode is not \'Local VPN\'");
        return item6;
    }
}
