package lowered.q0;

/** q0.a$l */
public final class a$l {
    /** Ljava/util/List; */
    public Object a;
    public String b;
    /** Lq4/a; */
    public Object c;

    /** <init>(Ljava/util/List;Ljava/lang/String;Lq4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "files";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q0.a$l) self).a = arg1;
        ((api.q0.a$l) self).b = arg2;
        ((api.q0.a$l) self).c = arg3;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q0.a$l) self).a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    l1 = 0L;
                    l3 = l1;
                case 1:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.l4.e.class);
                case 3:
                    try {
                        o6 = ((api.q0.a$l) self).c;
                        l5 = ((api.l4.c) o6).q(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o6 = api.q0.a.e();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "The error occurred while getting length of file ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o6).error(o5);
                    l5 = l1;
                case 6:
                    l3 = l3 + l5;
                    block = 1; continue;
                case 7:
                    return l3;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.a$l) self).a;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.a$l) self).b;
        return o0;
    }
}
