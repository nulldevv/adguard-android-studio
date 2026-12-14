package lowered.U2;

/** U2.a */
public final class a {
    /** LT2/i; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(LT2/i;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "log";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.U2.a) self).a = arg1;
        ((api.U2.a) self).b = arg2;
        return;
    }

    /** a(LT2/f;)LT2/l; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.U2.a) self).a;
                        arg1 = ((api.T2.i) o0).a(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.T2.f) arg1).f();
                    o1 = api.T2.p.b(o1);
                    o2 = ((api.java.lang.Throwable) o0).getMessage();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The request to \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\' could not be performed: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.U2.a) self).e(o1);
                    o1 = api.T2.l.f;
                    arg1 = ((api.T2.l$a) o1).a(arg1, o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.T2.a$a.g(self, arg1, arg2);
        return arg1;
    }

    /** c(Ljava/lang/String;LT2/n;Lkotlin/jvm/functions/Function1;)LT2/l; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.T2.a$a.c(self, arg1, arg2, arg3);
        return arg1;
    }

    /** d(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.T2.a$a.e(self, arg1, arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.U2.a) self).b;
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }
}
