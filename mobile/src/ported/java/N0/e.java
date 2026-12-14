package N0;

/** LicenseActivationAssistant.kt */
public final class e {
    public static final N0.e a;

    static {
        N0.e item = new N0.e();
        a = item;
    }

    public e() {}

    public final N0.c a(K0.a plusManager, w2.b activationStrategy) {
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) activationStrategy, "activationStrategy");
        N0.k item = plusManager.cb();
        boolean flag = M0.a.d(item);
        boolean flag2 = (flag ^ true);
        K0.a$a$b$a item2 = K0.a$a$b$a.a;
        N0.k item3 = K0.a$b.a(plusManager, (K0.a$a) item2, (K0.a$e) null, 2, (Object) null);
        boolean flag3 = M0.a.c(item3);
        boolean flag4 = M0.a.d(item3);
        int[] array = N0.e$a.a;
        int value = ((Enum) activationStrategy).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            if (!flag4) {
                N0.c$a item4 = N0.c$a.a;
                return item4;
            }
            N0.c$b item5 = new N0.c$b(activationStrategy);
            return item5;
        }
        if (value2 != 2) {
            e7.l item6 = new e7.l();
            throw item6;
        }
        if (!flag3) {
            if (!flag2) {
                N0.c$a item7 = N0.c$a.a;
                return item7;
            }
            if (!flag4) {
                N0.c$a item8 = N0.c$a.a;
                return item8;
            }
            w2.b item9 = w2.b.Trial;
            N0.c$b item10 = new N0.c$b(item9);
            return item10;
        }
        N0.c$b item11 = new N0.c$b(activationStrategy);
        return item11;
    }
}
