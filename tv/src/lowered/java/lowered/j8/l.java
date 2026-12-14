package lowered.j8;

/** j8.l */
public final class l {
    /** Lm8/m; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.o8.a) self).$init();
        o0 = api.m8.m.$allocate();
        ((api.m8.m) o0).$init();
        ((api.j8.l) self).a = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.j8.l) self).b = o0;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.l) self).b;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.j8.l) self).b;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.CharSequence.class);
                    i1 = api.l8.d.f(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 6:
                    i3 = i0 + 1;
                    if (i2 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.j8.l) self).b;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    ((api.java.lang.StringBuilder) o1).append$3(o3);
                    i3 = 10;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.j8.l) self).a;
                    ((api.m8.m) o1).o(o0);
                    return;
            }
        }
    }

    /** d(Lo8/h;)Lo8/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o8.h) arg1).b();
                    i1 = api.l8.d.a;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.o8.h) arg1).g();
                    i0 = api.l8.d.a;
                    iA1 = iA1 + i0;
                    arg1 = api.o8.c.a(iA1);
                    return arg1;
                case 2:
                    i0 = ((api.o8.h) arg1).a();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.o8.h) arg1).d();
                    arg1 = api.o8.c.b(iA1);
                    return arg1;
                case 4:
                    arg1 = api.o8.c.d();
                    return arg1;
            }
        }
    }

    /** g()Lm8/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.l) self).a;
        return o0;
    }

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.l) self).b;
        ((api.java.util.List) o0).add(arg1);
        return;
    }
}
