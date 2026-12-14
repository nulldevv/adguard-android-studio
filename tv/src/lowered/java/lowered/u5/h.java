package lowered.u5;

/** u5.h */
public final class h {
    public String a;
    /** Lu5/m; */
    public Object b;
    /** Lo5/b; */
    public Object c;
    /** Lo5/b; */
    public Object d;
    /** Ljava/lang/StringBuilder; */
    public Object e;
    public int f;
    public int g;
    /** Lu5/l; */
    public Object h;
    public int i;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                    o0 = ((api.java.lang.String) arg1).getBytes(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 7; continue; }
                case 2:
                    i4 = ((byte[]) o0)[i3];
                    i4 = i4 & 255;
                    i4 = (char) i4;
                    i5 = 63;
                    if (i4 != i5) { block = 6; continue; }
                case 3:
                    i6 = ((api.java.lang.String) arg1).charAt(i3);
                    if (i6 != i5) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Message contains characters outside ISO-8859-1 encoding.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.u5.h) self).a = o0;
                    o0 = api.u5.m.FORCE_NONE;
                    ((api.u5.h) self).b = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    iA1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o0).$init(iA1);
                    ((api.u5.h) self).e = o0;
                    iA1 = -1;
                    ((api.u5.h) self).g = iA1;
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.u5.h) self).e;
        i0 = ((api.java.lang.StringBuilder) o0).length();
        return i0;
    }

    /** b()Ljava/lang/StringBuilder; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.h) self).e;
        return o0;
    }

    /** c()C */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.u5.h) self).a;
        i1 = ((api.u5.h) self).f;
        i0 = ((api.java.lang.String) o0).charAt(i1);
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.h) self).a;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.h) self).g;
        return i0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.u5.h) self).h();
        i1 = ((api.u5.h) self).f;
        i0 = i0 - i1;
        return i0;
    }

    /** g()Lu5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.h) self).h;
        return o0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.u5.h) self).a;
        i0 = ((api.java.lang.String) o0).length();
        i1 = ((api.u5.h) self).i;
        i0 = i0 - i1;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u5.h) self).f;
                    i1 = ((api.u5.h) self).h();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.u5.h) self).g = i0;
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.u5.h) self).h = o0;
        return;
    }

    /** l(Lo5/b;Lo5/b;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.u5.h) self).c = arg1;
        ((api.u5.h) self).d = arg2;
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        ((api.u5.h) self).i = arg1;
        return;
    }

    /** n(Lu5/m;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.u5.h) self).b = arg1;
        return;
    }

    /** o(I)V */
    public static void o(Object self, int arg1) throws Throwable {
        ((api.u5.h) self).g = arg1;
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.h) self).a();
        ((api.u5.h) self).q(i0);
        return;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.h) self).h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.u5.l) o0).a();
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.u5.h) self).b;
                    o1 = ((api.u5.h) self).c;
                    o2 = ((api.u5.h) self).d;
                    i3 = 1;
                    oA1 = api.u5.l.l(arg1, o0, o1, o2, i3);
                    ((api.u5.h) self).h = oA1;
                case 3:
                    return;
            }
        }
    }

    /** r(C)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.h) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.h) self).e;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        return;
    }
}
