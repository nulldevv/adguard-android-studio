package lowered.N4;

/** N4.a$u */
public final class a$u {
    /** LN4/P$d; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;

    /** <init>(LN4/P$d;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.N4.a$u) self).e = arg1;
        ((api.N4.a$u) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(I)Ljava/lang/Boolean; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a$u) self).e;
                    oA1 = ((api.N4.P$d) o0).t(arg1);
                    if (oA1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.N4.a$u) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 7; continue;
                case 6:
                    arg1 = 1;
                case 7:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    return oA1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        arg1 = ((api.N4.a$u) self).a(iA1);
        return arg1;
    }
}
