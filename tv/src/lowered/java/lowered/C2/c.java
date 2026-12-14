package lowered.C2;

/** C2.c */
public final class c {
    public String a;
    /** Ljava/io/File; */
    public Object b;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "path";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C2.c) self).a = arg1;
        o0 = api.java.io.File.$allocate();
        ((api.java.io.File) o0).$init(arg1);
        ((api.C2.c) self).b = o0;
        return;
    }

    /** a(LC2/c;)Ljava/io/File; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.C2.c) arg1).b;
        return arg1;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        l0 = 0L;
        o0 = api.java.lang.Long.valueOf(l0);
        o1 = api.C2.c$a.e;
        o0 = ((api.C2.c) self).c(self, o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** c(LC2/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = arg1;
                case 4:
                    return arg2;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C2.c) self).a;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.C2.c$b.e;
        o0 = ((api.C2.c) self).c(self, o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }
}
