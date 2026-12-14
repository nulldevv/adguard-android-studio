package lowered.C4;

/** C4.h */
public final class h {
    /** LC4/h$a; */
    public static Object r;
    /** LC3/n; */
    public static Object s;
    /** Landroid/app/Activity; */
    public Object a;
    public String b;
    /** Lm3/e; */
    public Object c;
    public boolean d;
    /** Ly4/n; */
    public Object e;
    /** Ly4/l; */
    public Object f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    /** Ly4/d$c; */
    public Object k;
    /** Ly4/d$f; */
    public Object l;
    /** Ly4/d$a; */
    public Object m;
    /** Ly4/d$e; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;
    /** LE4/j; */
    public Object p;
    public int q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C4.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C4.h$a) o0).$init(o1);
        api.C4.h.r = o0;
        o0 = api.C3.q.a;
        o1 = api.C4.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.C4.h.s = o0;
        return;
    }

    /** <init>(Landroid/app/Activity;Ljava/lang/String;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C4.h) self).a = arg1;
        ((api.C4.h) self).b = arg2;
        ((api.C4.h) self).c = arg3;
        iA2 = 1;
        ((api.C4.h) self).d = iA2;
        arg3 = api.y4.n.Default;
        ((api.C4.h) self).e = arg3;
        arg3 = api.y4.l.Default;
        ((api.C4.h) self).f = arg3;
        iA3 = api.i3.b.P;
        arg3 = api.y3.l.c(arg1, iA3);
        i0 = api.i3.b.Q;
        arg1 = api.com.adguard.mobile.multikit.common.ui.extension.e.e(arg3, arg1, i0);
        iA3 = api.i3.b.w0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        iA1 = api.y3.b.b(arg1, iA3, i2, i0, o1);
        ((api.C4.h) self).g = iA1;
        ((api.C4.h) self).i = iA2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.C4.h) self).o = arg1;
        return;
    }

    /** a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.C4.h) self).o;
        o1 = api.F4.c.$allocate();
        o2 = ((api.C4.h) self).a;
        ((api.F4.c) o1).$init(arg1, arg2, o2);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(o1);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** b()Ljava/util/ArrayList; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.h) self).o;
        return o0;
    }

    /** c()Landroid/app/Activity; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.h) self).a;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.h) self).b;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.C4.h) self).q;
        i1 = i0 + 1;
        ((api.C4.h) self).q = i1;
        return i0;
    }

    /** f(Ly4/d$a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.C4.h) self).m = arg1;
        return;
    }

    /** g(Ly4/d$c;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.C4.h) self).k = arg1;
        return;
    }

    /** h(Ly4/d$e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.C4.h) self).n = arg1;
        return;
    }

    /** i(Ly4/d$f;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.C4.h) self).l = arg1;
        return;
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.F4.d.$allocate();
        ((api.F4.d) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.F4.d) o0).a();
        ((api.C4.h) self).p = arg1;
        return;
    }

    /** k(Ly4/l;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.C4.h) self).f = arg1;
        return;
    }

    /** l(LA4/A;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o1 = ((api.C4.h) self).l;
        o3 = ((api.C4.h) self).k;
        o4 = ((api.C4.h) self).m;
        o5 = ((api.C4.h) self).n;
        i6 = ((api.C4.h) self).h;
        i7 = ((api.C4.h) self).g;
        i8 = ((api.C4.h) self).d;
        i9 = ((api.C4.h) self).i;
        i10 = ((api.C4.h) self).j;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        ((api.A4.A) o0).j(o1, o2, o3, o4, o5, i6, i7, i8, i9, i10);
        return;
    }

    /** m(LF4/b;LB4/b;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.F4.a) arg1).b();
        i1 = ((api.F4.b) arg1).e();
        arg1 = ((api.F4.b) arg1).d();
        ((api.B4.b) arg2).i(o0, i1, arg1);
        return;
    }

    /** n(LF4/c;LB4/d;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o1 = ((api.F4.a) arg1).b();
        o2 = ((api.F4.c) arg1).j();
        o3 = ((api.F4.c) arg1).h();
        o4 = ((api.F4.c) arg1).i();
        o5 = ((api.F4.c) arg1).g();
        o6 = ((api.F4.c) arg1).f();
        o0 = arg2;
        ((api.B4.d) o0).y(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** o(LI4/i;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C4.h) self).o;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    i2 = api.f7.L.d(i2);
                    i3 = 16;
                    i2 = api.z7.l.c(i2, i3);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.F4.a.class);
                    o5 = ((api.I4.i) arg1).a();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.B4.a.class);
                    i7 = ((api.B4.a) o7).b();
                    i8 = ((api.F4.a) o4).a();
                    if (i7 != i8) { block = 3; continue; }
                case 5:
                    o3 = o6;
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.B4.a.class);
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 1; continue;
                case 7:
                    o0 = ((api.java.util.Map) o1).values();
                    i0 = ((api.java.util.Collection) o0).contains(o3);
                    if (i0 != 0) { block = 22; continue; }
                case 8:
                    i0 = ((api.java.util.Map) o1).size();
                    o2 = ((api.C4.h) self).o;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i0 != i2) { block = 22; continue; }
                case 9:
                    o0 = ((api.C4.h) self).o;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o2 = ((api.I4.i) arg1).a();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 != i2) { block = 22; continue; }
                case 10:
                    o0 = ((api.java.util.Map) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.F4.a.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.B4.a.class);
                    i4 = (o2 instanceof api.F4.c ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 13:
                    i4 = (o1 instanceof api.B4.d ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.F4.c.class);
                    o1 = bridge.Runtime.cast(o1, api.B4.d.class);
                    ((api.C4.h) self).n(o2, o1);
                    block = 11; continue;
                case 15:
                    i4 = (o2 instanceof api.F4.b ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 16:
                    i4 = (o1 instanceof api.B4.b ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o2 = bridge.Runtime.cast(o2, api.F4.b.class);
                    o1 = bridge.Runtime.cast(o1, api.B4.b.class);
                    ((api.C4.h) self).m(o2, o1);
                    block = 11; continue;
                case 18:
                    arg1 = ((api.java.lang.Object) o2).$getClass();
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o3 = ((api.java.lang.Object) o1).$getClass();
                case 20:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Wrong packager-inflater pair: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 21:
                    o0 = ((api.I4.i) arg1).g();
                    o1 = ((api.C4.h) self).p;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.I4.i) arg1).f();
                    o1 = ((api.C4.h) self).e;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.I4.i) arg1).e();
                    o1 = ((api.C4.h) self).f;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    arg1 = ((api.I4.i) arg1).d();
                    ((api.C4.h) self).l(arg1);
                    return;
                case 22:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Wrong count of inflaters";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
