package lowered.I2;

/** I2.v */
public final class v {
    /** LI2/v$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** LC/d; */
    public Object e;
    public String f;
    public String g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.v$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.v$a) o0).$init(o1);
        api.I2.v.h = o0;
        o0 = api.C3.q.a;
        o1 = api.I2.v.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I2.v.i = o0;
        return;
    }

    /** <init>(LC/d;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "extension-editor";
        ((api.M5.b) self).$init(arg2, o0, arg3);
        ((api.I2.v) self).e = arg1;
        arg1 = "";
        ((api.I2.v) self).f = arg1;
        ((api.I2.v) self).g = arg1;
        return;
    }

    /** m(LI2/v;LI2/v$b;)LI2/v$b; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M5.b) arg1).c(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.I2.v$b.class);
        return arg1;
    }

    /** n(LI2/v;)Ljava/lang/String; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.I2.v) arg1).g;
        return arg1;
    }

    /** o(LI2/v;)LC/d; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I2.v) arg1).e;
        return arg1;
    }

    /** p(LI2/v;LI2/v$d;LI2/v$e;)Ljava/lang/String; */
    public static Object p(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.v) arg1).z(arg2, arg3);
        return arg1;
    }

    /** q(LI2/v;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I2.v) arg1).f;
        return arg1;
    }

    /** r()LC3/n; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.I2.v.i;
        return o0;
    }

    /** s(LI2/v;)Lf5/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).g();
        return arg1;
    }

    /** t(LI2/v;LC/a;LI2/v$d;)Z */
    public static int t(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.v) arg1).B(arg2, arg3);
        return iA0;
    }

    /** u(LI2/v;LC/a;LI2/v$b;)LI2/v$b; */
    public static Object u(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.v) arg1).E(arg2, arg3);
        return arg1;
    }

    /** v(LI2/v;Ljava/lang/String;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.I2.v) arg1).g = arg2;
        return;
    }

    /** w(LI2/v;Ljava/lang/String;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.I2.v) arg1).f = arg2;
        return;
    }

    /** A(Ljava/lang/String;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$k.$allocate();
        ((api.I2.v$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** B(LC/a;LI2/v$d;)Z */
    public static int B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.C.a) arg1).d();
                    arg1 = ((api.C.c) arg1).j();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    o0 = api.I2.v$d$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.I2.v) self).e;
                    iA1 = ((api.C.d) arg2).R8(arg1);
                    block = 9; continue;
                case 4:
                    i0 = (arg2 instanceof api.I2.v$d$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.I2.v$d$b.class);
                    arg2 = ((api.I2.v$d$b) arg2).a();
                    iA2 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA2 != 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.I2.v) self).e;
                    iA1 = ((api.C.d) arg2).R8(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    return iA1;
                case 10:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** C(LC/a;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$l.$allocate();
        ((api.I2.v$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** D(Ljava/lang/String;LI2/v$e;)V */
    public static void D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extensionType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$m.$allocate();
        ((api.I2.v$m) o1).$init(arg1, arg2, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** E(LC/a;LI2/v$b;)LI2/v$b; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.a) arg1).d();
                    o0 = ((api.C.c) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o1 = ((api.I2.v$b) arg2).a();
                    o2 = api.I2.v$d$a.a;
                    i2 = api.kotlin.jvm.internal.p.b(o1, o2);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.I2.v) self).e;
                    i0 = ((api.C.d) o1).R8(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.I2.v$g$a.a;
                    ((api.I2.v$b) arg2).i(o0);
                    o0 = api.I2.v$f$a.$allocate();
                    ((api.I2.v$f$a) o0).$init(arg1);
                    ((api.I2.v$b) arg2).g(o0);
                    block = 18; continue;
                case 5:
                    o0 = api.I2.v$g$c.$allocate();
                    o1 = api.I2.v$h.Save;
                    ((api.I2.v$g$c) o0).$init(o1, o4, i3, o4);
                    ((api.I2.v$b) arg2).i(o0);
                    o0 = ((api.I2.v) self).e;
                    ((api.C.d) o0).X9(arg1);
                    block = 18; continue;
                case 6:
                    i2 = (o1 instanceof api.I2.v$d$b ? 1 : 0);
                    if (i2 == 0) { block = 18; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.I2.v$d$b.class);
                    o1 = ((api.I2.v$d$b) o1).a();
                    i2 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i2 = i2 ^ 1;
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.I2.v$g$c.$allocate();
                    o1 = api.I2.v$h.Save;
                    ((api.I2.v$g$c) o0).$init(o1, o4, i3, o4);
                    ((api.I2.v$b) arg2).i(o0);
                    o0 = ((api.I2.v) self).e;
                    ((api.C.d) o0).o1(arg1);
                    arg1 = ((api.M5.b) self).c(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.I2.v$b.class);
                    return arg1;
                case 9:
                    o2 = ((api.I2.v) self).e;
                    i2 = ((api.C.d) o2).R8(o0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.I2.v$g$a.a;
                    ((api.I2.v$b) arg2).i(o0);
                    o0 = api.I2.v$f$a.$allocate();
                    ((api.I2.v$f$a) o0).$init(arg1);
                    ((api.I2.v$b) arg2).g(o0);
                    arg1 = ((api.M5.b) self).c(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.I2.v$b.class);
                    return arg1;
                case 11:
                    o2 = ((api.I2.v) self).e;
                    o2 = ((api.C.d) o2).U8();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.C.a.class);
                    o5 = ((api.C.a) o5).d();
                    o5 = ((api.C.c) o5).j();
                    i5 = api.kotlin.jvm.internal.p.b(o5, o1);
                    if (i5 == 0) { block = 12; continue; }
                case 14:
                    o4 = o3;
                case 15:
                    o4 = bridge.Runtime.cast(o4, api.C.a.class);
                    if (o4 == null) { block = 17; continue; }
                case 16:
                    o1 = ((api.I2.v) self).e;
                    ((api.C.d) o1).g0(o4);
                case 17:
                    o1 = ((api.I2.v) self).e;
                    ((api.C.d) o1).X9(arg1);
                    arg1 = api.I2.v$g$c.$allocate();
                    o1 = api.I2.v$h.Save;
                    ((api.I2.v$g$c) arg1).$init(o1, o0);
                    ((api.I2.v$b) arg2).i(arg1);
                case 18:
                    arg1 = ((api.M5.b) self).c(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.I2.v$b.class);
                    return arg1;
            }
        }
    }

    /** F(Ljava/lang/String;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$n.$allocate();
        ((api.I2.v$n) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$o.$allocate();
        ((api.I2.v$o) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$p.$allocate();
        ((api.I2.v$p) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.v) self).k();
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.v$b.class);
        arg2 = bridge.Runtime.cast(arg2, api.I2.v$b.class);
        ((api.I2.v) self).l(arg1, arg2);
        return;
    }

    /** k()LI2/v$b; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o6 = api.I2.v$b.$allocate();
        o1 = api.I2.v$d$a.a;
        o2 = api.I2.v$e.Userscript;
        o4 = api.I2.v$g$a.a;
        i5 = 0;
        o5 = null;
        o3 = "";
        o0 = o6;
        ((api.I2.v$b) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** l(LI2/v$b;LI2/v$b;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.M5.b) self).$parent$e(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.v$b) arg1).a();
                    ((api.I2.v$b) arg2).f(o0);
                    o0 = ((api.I2.v$b) arg1).e();
                    ((api.I2.v$b) arg2).j(o0);
                    o0 = ((api.I2.v$b) arg1).d();
                    ((api.I2.v$b) arg2).i(o0);
                    arg1 = ((api.I2.v$b) arg1).b();
                    ((api.I2.v$b) arg2).g(arg1);
                case 2:
                    arg1 = ((api.I2.v) self).g;
                    ((api.I2.v$b) arg2).h(arg1);
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.v$j.$allocate();
        ((api.I2.v$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(LI2/v$e;)Ljava/lang/String; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.v$i.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = "/* ==UserStyle==\n@name New userstyle\n@version 1.0\n==/UserStyle== */\nbody {\n/* No styles yet... */\n}";
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = "// ==UserScript==\n// @name New userscript\n// @version 1.0\n// ==/UserScript==\nfunction main() {\n// Do something...\n}\nmain();\n";
                case 5:
                    return arg1;
            }
        }
    }

    /** z(LI2/v$d;LI2/v$e;)Ljava/lang/String; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.v) self).f;
                    i1 = api.N8.o.y(o0);
                    if (i1 == 0) { block = 14; continue; }
                case 1:
                    o0 = api.I2.v$d$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.I2.v) self).y(arg2);
                case 3:
                    o0 = arg1;
                    block = 14; continue;
                case 4:
                    i0 = (arg1 instanceof api.I2.v$d$b ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.I2.v) self).e;
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o2 = ((api.C.a) o2).d();
                    o2 = ((api.C.c) o2).j();
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.I2.v$d$b.class);
                    o3 = ((api.I2.v$d$b) o3).a();
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.C.a) o1).f();
                    if (arg1 != null) { block = 3; continue; }
                case 12:
                    arg1 = ((api.I2.v) self).y(arg2);
                    block = 3; continue;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    return o0;
            }
        }
    }
}
