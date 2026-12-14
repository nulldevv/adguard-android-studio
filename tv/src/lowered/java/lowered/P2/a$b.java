package lowered.P2;

/** P2.a$b */
public final class a$b {
    /** LB6/a; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** LB6/a; */
    public Object j;
    /** LP2/a; */
    public Object k;

    /** <init>(LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LP2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.P2.a$b) self).e = arg1;
        ((api.P2.a$b) self).i = arg2;
        ((api.P2.a$b) self).j = arg3;
        ((api.P2.a$b) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lr2/i;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = ((api.P2.a$b) self).e;
                        arg1 = ((api.B6.a) arg1).invoke();
                        arg1 = bridge.Runtime.cast(arg1, api.m6.n.class);
                        o0 = ((api.m6.n) arg1).a();
                        o0 = bridge.Runtime.cast(o0, api.P2.d.class);
                        arg1 = ((api.m6.n) arg1).b();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                        o1 = ((api.P2.a$b) self).i;
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                        o0 = ((api.P2.a$b) self).j;
                        if (iA1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.B6.a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = api.P2.a.R1();
                    o0 = ((api.P2.a$a) o0).a();
                    o1 = ((api.P2.a$b) self).k;
                    o1 = api.P2.a.T1(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Update flow failed in module \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\', forcing finish";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(o1, arg1);
                    arg1 = ((api.P2.a$b) self).i;
                    o0 = api.P2.a$b$a.$allocate();
                    ((api.P2.a$b$a) o0).$init();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = ((api.P2.a$b) self).j;
                    ((api.B6.a) arg1).invoke();
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.r2.i.class);
        arg1 = ((api.P2.a$b) self).a(arg1);
        return arg1;
    }
}
