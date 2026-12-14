package lowered.x;

/** x.b */
public final class b {
    /** Lt4/c; */
    public Object a;
    /** Lt1/x; */
    public Object b;
    /** Lt1/L; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;

    /** <init>(Lt4/c;Lt1/x;Lt1/L;Lp2/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "buildAuthenticity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "generalSettingsStorage";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "plusSettingsStorage";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.x.b) self).a = arg1;
        ((api.x.b) self).b = arg2;
        ((api.x.b) self).c = arg3;
        o6 = api.x.b$a.$allocate();
        ((api.x.b$a) o6).$init(self);
        arg1 = api.H0.j.class;
        o2 = api.kotlin.jvm.internal.G.b(arg1);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg4;
        ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        return;
    }

    /** d(Lx/b;LH0/j;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.x.b) arg1).f(arg2);
        return;
    }

    /** a()LM2/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        o14 = api.M2.h.$allocate();
        i12 = 2047;
        i13 = 0;
        o13 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o0 = o14;
        ((api.M2.h) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        o0 = api.M2.v.a;
        o1 = ((api.x.b) self).b;
        o1 = ((api.t1.x) o1).b();
        o0 = ((api.M2.v) o0).a(o1);
        ((api.M2.h) o14).j(o0);
        ((api.x.b) self).g(o14);
        return o14;
    }

    /** b(LM2/h;)LM2/h; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "current";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.M2.v.a;
        o1 = ((api.x.b) self).b;
        o1 = ((api.t1.x) o1).b();
        o0 = ((api.M2.v) o0).a(o1);
        ((api.M2.h) arg1).j(o0);
        ((api.x.b) self).g(arg1);
        return arg1;
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "callback";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.x.b) self).d = arg1;
        return;
    }

    /** e()LH0/i; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H0.i$t.e;
                case 2:
                    return o0;
            }
        }
    }

    /** f(LH0/j;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.x.b) self).d;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.M2.i.Licensing;
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                case 2:
                    return;
            }
        }
    }

    /** g(LM2/h;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x.b) self).e();
                    i1 = (o0 instanceof api.H0.i$n ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.H0.i$n.class);
                    o0 = ((api.H0.i$n) o0).b();
                    o1 = api.H0.i$l$a.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.M2.l.Lifetime;
                    block = 44; continue;
                case 3:
                    o1 = api.H0.i$l$b.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = (o0 instanceof api.H0.i$l$c ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.M2.l.Other;
                    block = 44; continue;
                case 7:
                    i0 = (o0 instanceof api.H0.i$l$d ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.M2.l.Other;
                    block = 44; continue;
                case 9:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    i1 = (o0 instanceof api.H0.i$o ? 1 : 0);
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    o0 = bridge.Runtime.cast(o0, api.H0.i$o.class);
                    o0 = ((api.H0.i$o) o0).f();
                    o1 = api.x.b$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i3) { block = 15; continue; }
                case 12:
                    if (i0 != i2) { block = 14; continue; }
                case 13:
                    o0 = api.M2.l.Annual;
                    block = 44; continue;
                case 14:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 15:
                    o0 = api.M2.l.Monthly;
                    block = 44; continue;
                case 16:
                    i1 = (o0 instanceof api.H0.i$p ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.H0.i$p.class);
                    o0 = ((api.H0.i$p) o0).f();
                    o1 = api.x.b$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i3) { block = 21; continue; }
                case 18:
                    if (i0 != i2) { block = 20; continue; }
                case 19:
                    o0 = api.M2.l.Annual;
                    block = 44; continue;
                case 20:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    o0 = api.M2.l.Monthly;
                    block = 44; continue;
                case 22:
                    o1 = api.H0.i$d.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 43; continue;
                case 24:
                    o1 = api.H0.i$a.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 43; continue;
                case 26:
                    o1 = api.H0.i$t.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    block = 43; continue;
                case 28:
                    i1 = (o0 instanceof api.H0.i$j ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    block = 43; continue;
                case 30:
                    i1 = (o0 instanceof api.H0.i$c ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    block = 43; continue;
                case 32:
                    i1 = (o0 instanceof api.H0.i$k ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    block = 43; continue;
                case 34:
                    i1 = (o0 instanceof api.H0.i$i ? 1 : 0);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    block = 43; continue;
                case 36:
                    i1 = (o0 instanceof api.H0.i$b ? 1 : 0);
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    block = 43; continue;
                case 38:
                    i1 = (o0 instanceof api.H0.i$e ? 1 : 0);
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    block = 43; continue;
                case 40:
                    i1 = (o0 instanceof api.H0.i$s ? 1 : 0);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i0 = (o0 instanceof api.H0.i$f ? 1 : 0);
                    if (i0 == 0) { block = 76; continue; }
                case 43:
                    o0 = api.M2.l.Other;
                case 44:
                    ((api.M2.h) arg1).k(o0);
                    o0 = ((api.x.b) self).a;
                    o0 = ((api.t4.c) o0).a();
                    o1 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 74; continue; }
                case 45:
                    o0 = ((api.x.b) self).e();
                    o1 = api.H0.i$t.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    block = 60; continue;
                case 47:
                    i1 = (o0 instanceof api.H0.i$b ? 1 : 0);
                    if (i1 == 0) { block = 49; continue; }
                case 48:
                    block = 60; continue;
                case 49:
                    o1 = api.H0.i$d.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 51; continue; }
                case 50:
                    block = 60; continue;
                case 51:
                    o1 = api.H0.i$a.e;
                    i1 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i1 == 0) { block = 53; continue; }
                case 52:
                    block = 60; continue;
                case 53:
                    i1 = (o0 instanceof api.H0.i$i ? 1 : 0);
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    block = 60; continue;
                case 55:
                    i1 = (o0 instanceof api.H0.i$j ? 1 : 0);
                    if (i1 == 0) { block = 57; continue; }
                case 56:
                    block = 60; continue;
                case 57:
                    i1 = (o0 instanceof api.H0.i$c ? 1 : 0);
                    if (i1 == 0) { block = 59; continue; }
                case 58:
                    block = 60; continue;
                case 59:
                    i1 = (o0 instanceof api.H0.i$k ? 1 : 0);
                    if (i1 == 0) { block = 61; continue; }
                case 60:
                    o0 = api.M2.f.Free;
                    block = 75; continue;
                case 61:
                    i1 = (o0 instanceof api.H0.i$f ? 1 : 0);
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    block = 64; continue;
                case 63:
                    i1 = (o0 instanceof api.H0.i$s ? 1 : 0);
                    if (i1 == 0) { block = 65; continue; }
                case 64:
                    o0 = api.M2.f.Trial;
                    block = 75; continue;
                case 65:
                    i1 = (o0 instanceof api.H0.i$n ? 1 : 0);
                    if (i1 == 0) { block = 67; continue; }
                case 66:
                    block = 72; continue;
                case 67:
                    i1 = (o0 instanceof api.H0.i$o ? 1 : 0);
                    if (i1 == 0) { block = 69; continue; }
                case 68:
                    block = 72; continue;
                case 69:
                    i1 = (o0 instanceof api.H0.i$p ? 1 : 0);
                    if (i1 == 0) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    i0 = (o0 instanceof api.H0.i$e ? 1 : 0);
                    if (i0 == 0) { block = 73; continue; }
                case 72:
                    o0 = api.M2.f.Premium;
                    block = 75; continue;
                case 73:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 74:
                    o0 = api.M2.f.Mod;
                case 75:
                    ((api.M2.h) arg1).i(o0);
                    return;
                case 76:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
