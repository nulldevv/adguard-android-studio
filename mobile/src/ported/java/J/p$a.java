package J;

/** RootGeneration.kt */
public final class p$a {
    public p$a() {}

    public p$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final J.p a(I5.b$b rootMethod, int value) {
        kotlin.jvm.internal.p.g((Object) rootMethod, "rootMethod");
        I5.b$b$b item = I5.b$b$b.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) rootMethod, (Object) item);
        if (!flag) {
            I5.b$b$a$a item2 = I5.b$b$a$a.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) rootMethod, (Object) item2);
            if (!flag2) {
                I5.b$b$a$b item3 = I5.b$b$a$b.a;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) rootMethod, (Object) item3);
                if (!flag3) {
                    e7.l item4 = new e7.l();
                    throw item4;
                }
                if (value < 24) {
                    if (value < 0) {
                        return J.p.Unknown;
                    }
                    if (value >= 24) {
                        return J.p.Unknown;
                    }
                    J.p item5 = J.p.Legacy;
                    return item5;
                }
                J.p item6 = J.p.Modern;
                return item6;
            }
            J.p item7 = J.p.Modern;
            return item7;
        }
        J.p item8 = J.p.Legacy;
        return item8;
    }
}
