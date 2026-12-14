package lowered.E;

/** E.l$e */
public final class l$e {
    /** LE/l; */
    public Object e;

    /** <init>(LE/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E.l$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.l$e) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.E.l.U1();
                    o1 = "Request \'clear all filtering logs\' received";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.E.l$e) self).e;
                    o0 = api.E.l.R1(o0);
                    ((api.java.util.ArrayDeque) o0).clear();
                case 1:
                    try {
                        o0 = ((api.E.l$e) self).e;
                        o0 = api.E.l.W1(o0);
                        ((api.p1.c) o0).a();
                        o0 = ((api.E.l$e) self).e;
                        i1 = 0;
                        o1 = null;
                        api.E.l.a2(o0, o1);
                        o0 = ((api.E.l$e) self).e;
                        o0 = api.E.l.O0(o0);
                        o1 = api.E.m.$allocate();
                        o2 = "";
                        ((api.E.m) o1).$init(o2);
                        o2 = api.E.m.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        ((api.p2.e) o0).b(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.E.l.U1();
                    o2 = "Can\'t clear all filtering logs";
                    ((api.F2.n) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }
}
