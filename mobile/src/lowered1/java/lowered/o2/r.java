package lowered.o2;

/** o2.r */
public final class r {
    /** LC/d; */
    public Object e;
    /** LK0/a; */
    public Object i;
    /** LF5/f; */
    public Object j;

    /** <init>(LC/d;LK0/a;LF5/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.r) self).e = arg1;
        ((api.o2.r) self).i = arg2;
        ((api.o2.r) self).j = arg3;
        return;
    }

    /** c(Lo2/r;)LC/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.r) arg1).e;
        return arg1;
    }

    /** d(Lo2/r;)LF5/f; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.r) arg1).j;
        return arg1;
    }

    /** e(Lo2/r;)LK0/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.r) arg1).i;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.o2.r) o0).e;
                    o1 = ((api.C.d) o1).U8();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    o4 = ((api.C.a) o3).d();
                    o4 = ((api.C.c) o4).j();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    o6 = ((api.C.a) o3).d();
                    o6 = ((api.C.c) o6).o();
                    o7 = api.java.lang.Boolean.TRUE;
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    i6 = api.e.l.k6;
                    block = 7; continue;
                case 6:
                    i6 = api.e.l.j6;
                case 7:
                    o9 = api.o2.A0$a.$allocate();
                    ((api.o2.A0$a) o9).$init(o4);
                    o8 = api.o2.u0.a;
                    o10 = ((api.o2.u0) o8).d();
                    o11 = api.o2.F0$f.$allocate();
                    o8 = ((api.C.a) o3).d();
                    o12 = ((api.o2.r) o0).j;
                    o8 = ((api.C.c) o8).g(o12);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    o8 = o4;
                case 9:
                    ((api.o2.F0$f) o11).$init(o8, o4);
                    o23 = api.o2.p0.$allocate();
                    o13 = api.o2.r$a.$allocate();
                    ((api.o2.r$a) o13).$init(i6, o3, o0);
                    o15 = api.o2.r$b.$allocate();
                    ((api.o2.r$b) o15).$init(o0);
                    o6 = api.z1.p.ExtensionsEnabled;
                    o19 = api.f7.V.c(o6);
                    i21 = 186;
                    i22 = 0;
                    o22 = null;
                    i14 = 0;
                    o14 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i20 = 0;
                    o20 = null;
                    o12 = o23;
                    ((api.o2.p0) o12).$init(o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
                    o3 = ((api.C.a) o3).d();
                    o3 = ((api.C.c) o3).k();
                    i3 = api.kotlin.jvm.internal.p.b(o3, o7);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = api.o2.F0$g.$allocate();
                    i6 = api.e.l.Bi;
                    i7 = 2;
                    ((api.o2.F0$g) o3).$init(i6, o5, i7, o5);
                    o13 = o3;
                    block = 12; continue;
                case 11:
                    o13 = o5;
                case 12:
                    o3 = api.o2.t0$e.$allocate();
                    o5 = api.o2.B0.$allocate();
                    i6 = api.e.f.E4;
                    o7 = api.o2.r$c.$allocate();
                    ((api.o2.r$c) o7).$init(o4);
                    ((api.o2.B0) o5).$init(i6, o7);
                    o6 = api.o2.t0$f.$allocate();
                    o7 = api.o2.r$d.$allocate();
                    ((api.o2.r$d) o7).$init(o0, o4);
                    o8 = api.o2.r$e.$allocate();
                    ((api.o2.r$e) o8).$init(o0, o4);
                    ((api.o2.t0$f) o6).$init(o7, o8);
                    ((api.o2.t0$e) o3).$init(o5, o6);
                    o5 = api.o2.y0.$allocate();
                    i19 = 616;
                    i20 = 0;
                    o20 = null;
                    i12 = 0;
                    o12 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i18 = 0;
                    o18 = null;
                    o8 = o5;
                    o16 = o3;
                    o17 = o23;
                    ((api.o2.y0) o8).$init(o9, o10, o11, o12, o13, o14, o15, o16, o17, i18, i19, o20);
                case 13:
                    if (o5 == null) { block = 1; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 15:
                    return o2;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.G0$a.a(self, arg1);
        return arg1;
    }
}
