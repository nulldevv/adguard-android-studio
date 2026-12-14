package lowered.l0;

/** l0.a$i */
public final class a$i {
    /** Lo3/c; */
    public Object a;
    public String b;
    /** Lt3/a; */
    public Object c;

    /** <init>(Lo3/c;Ljava/lang/String;Lt3/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l0.a$i) self).a = arg1;
        ((api.l0.a$i) self).b = arg2;
        ((api.l0.a$i) self).c = arg3;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.l0.a$i) self).c;
                        o1 = ((api.l0.a$i) self).a;
                        l0 = ((api.o3.a) o0).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.l0.a.a();
                    o1 = ((api.l0.a$i) self).a;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting length of file ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(o1);
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l0.a$i) self).b;
        return o0;
    }

    /** c()Lo3/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l0.a$i) self).a;
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l0.a$i) self).c;
        o1 = ((api.l0.a$i) self).a;
        ((api.o3.a) o0).m(o1);
        return;
    }
}
