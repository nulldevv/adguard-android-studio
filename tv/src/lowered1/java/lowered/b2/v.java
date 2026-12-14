package lowered.b2;

/** b2.v */
public final class v {
    /** Lb2/v$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lw/b; */
    public Object a;
    /** Lc4/h; */
    public Object b;
    /** Lp2/K; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b2.v$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.v$a) o0).$init(o1);
        api.b2.v.d = o0;
        o0 = api.F2.q.a;
        o1 = api.b2.v.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.b2.v.e = o0;
        return;
    }

    /** <init>(Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.v) self).a = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.v) self).b = arg1;
        arg1 = "tv-dns-protection-view-model";
        arg1 = ((api.p2.M) arg2).b(arg1);
        ((api.b2.v) self).c = arg1;
        return;
    }

    /** a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.b2.v) arg1).e(arg2, arg3);
        return arg1;
    }

    /** b(Lb2/v;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.v) arg1).a;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.v.e;
        return o0;
    }

    /** d(Lb2/v;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.b2.v) arg1).j();
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.v) self).h();
                    o1 = ((api.b2.v) self).a;
                    i2 = 1;
                    o1 = ((api.w.b) o1).u0(i2);
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.g1.b) o1).c();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.g1.a) o1).a();
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    o1 = ((api.b2.v) self).b;
                    o3 = api.b2.v$b.$allocate();
                    o4 = ((api.b2.v) self).a;
                    i4 = ((api.w.b) o4).R();
                    o5 = ((api.b2.v) self).a;
                    i5 = ((api.w.b) o5).d();
                    ((api.b2.v$b) o3).$init(i4, i2, i5, o0);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o3);
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    if (arg2 == null) { block = 6; continue; }
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.V7.o.K(arg2, arg1, i2, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    return arg2;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Upstream is empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Proto is empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stamp";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.v) self).c;
        o1 = api.b2.v$d.$allocate();
        ((api.b2.v$d) o1).$init(arg1, self);
        arg1 = ((api.p2.K) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.y4.b.class);
        arg1 = ((api.y4.b) arg1).a();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** g()Lc4/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.v) self).b;
        return o0;
    }

    /** h()Lb2/v$c; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.v) self).a;
                    o0 = ((api.w.b) o0).g1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.b2.v$c$c.a;
                    return o0;
                case 2:
                    o1 = ((api.b2.v) self).a;
                    i1 = ((api.w.b) o1).R0(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.b2.v$c$a.$allocate();
                    ((api.b2.v$c$a) o1).$init(o0);
                    return o1;
                case 4:
                    o1 = ((api.b2.v) self).a;
                    o1 = ((api.w.b) o1).i1(o0);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.b2.v$c$a.$allocate();
                    ((api.b2.v$c$a) o1).$init(o0);
                    return o1;
                case 6:
                    o2 = api.b2.v$c$b.$allocate();
                    ((api.b2.v$c$b) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.v) self).c;
        o1 = api.b2.v$e.$allocate();
        ((api.b2.v$e) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.v) self).c;
        o1 = api.b2.v$f.$allocate();
        ((api.b2.v$f) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.v) self).c;
        o1 = api.b2.v$g.$allocate();
        ((api.b2.v$g) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** m(Z)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.v) self).c;
        o1 = api.b2.v$h.$allocate();
        ((api.b2.v$h) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
