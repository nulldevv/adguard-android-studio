package w3;

/** PrivateDnsConflictEvaluator.kt */
public final class d {
    public static final w3.d a;

    static {
        w3.d item = new w3.d();
        a = item;
    }

    public d() {}

    public final w3.c a(w3.j state, boolean flag, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        if (flag2) {
            if (flag) {
                boolean flag4 = state instanceof w3.j$a;
                if (!flag4) {
                    w3.c$b item = new w3.c$b(state);
                    return item;
                }
                w3.c$c item2 = new w3.c$c("Private DNS is disabled");
                return item2;
            }
            if (flag3) {
                boolean flag5 = state instanceof w3.j$a;
                if (!flag5) {
                    w3.c$b item3 = new w3.c$b(state);
                    return item3;
                }
                w3.c$c item4 = new w3.c$c("Private DNS is disabled");
                return item4;
            }
            w3.c$c item5 = new w3.c$c("DNS protection is not running");
            return item5;
        }
        w3.c$c item6 = new w3.c$c("Routing mode is not \'Local VPN\'");
        return item6;
    }
}
