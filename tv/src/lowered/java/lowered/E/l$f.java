package lowered.E;

/** E.l$f */
public final class l$f {
    /** LE/l; */
    public Object e;

    /** <init>(LE/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E.l$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/ArrayDeque; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    o1 = ((api.E.l$f) self).e;
                case 1:
                    try {
                        o2 = api.E.l$f$a.$allocate();
                        ((api.E.l$f$a) o2).$init(o0, o1);
                        i3 = 0;
                        o3 = null;
                        api.E.l.Y1(o1, o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.E.l.U1();
                    o3 = "Can\'t init events, when get filtering log data, return empty list";
                    ((api.F2.n) o2).error(o3, o1);
                case 4:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.l$f) self).a();
        return o0;
    }
}
