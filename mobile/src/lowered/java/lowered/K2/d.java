package lowered.K2;

/** K2.d */
public abstract class d {
    /** LK2/d$a; */
    public static Object h;
    /** LO0/a; */
    public Object a;
    /** Lv2/A; */
    public Object b;
    /** Lm3/L; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Lm3/P; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object f;
    /** Lm3/H; */
    public Object g;

    /** l(Ljava/lang/String;)V */
    public abstract void l(String arg1);

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public abstract void n(String arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.d$a) o0).$init(o1);
        api.K2.d.h = o0;
        return;
    }

    /** <init>(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K2.d) self).a = arg2;
        ((api.K2.d) self).b = arg3;
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.K2.d) self).c = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.K2.d) self).d = arg1;
        arg1 = ((api.m3.N) arg4).getBackground();
        ((api.K2.d) self).e = arg1;
        return;
    }

    /** a(LK2/d;)Lm3/P; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.K2.d) arg1).e;
        return arg1;
    }

    /** b(LK2/d;)LO0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.K2.d) arg1).a;
        return arg1;
    }

    /** c(LK2/d;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.K2.d) arg1).m(arg2, arg3);
        return;
    }

    /** d(LK2/d;Lm3/H;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.K2.d) arg1).g = arg2;
        return;
    }

    /** e(LK2/d;Ljava/lang/Object;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.K2.d) arg1).f = arg2;
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.d) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.H) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.K2.d) self).g = o0;
                    ((api.K2.d) self).f = o0;
                    return;
            }
        }
    }

    /** g()Lm3/L; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.d) self).c;
        return o0;
    }

    /** h(Ljava/lang/String;)Ljava/util/List; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.d) self).a;
                    i0 = ((api.O0.a) o0).f3();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o0 = ((api.K2.d) self).a;
                    o0 = ((api.O0.a) o0).C9();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = 1;
                    i3 = api.N8.o.I(o3, arg1, i4);
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.List) o1).add(o2);
                    i2 = ((api.java.util.List) o1).size();
                    i3 = 10;
                    if (i2 != i3) { block = 6; continue; }
                case 9:
                    o0 = api.K2.d$b.$allocate();
                    ((api.K2.d$b) o0).$init(arg1);
                    arg1 = api.f7.q.S0(o1, o0);
                    i0 = 3;
                    arg1 = api.f7.q.U0(arg1, i0);
                    return arg1;
                case 10:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** i(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.K2.d) self).b;
                    arg1 = ((api.v2.A) o0).a(arg2, arg1);
                    return arg1;
                case 4:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$c.$allocate();
        ((api.K2.d$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k()Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.d) self).d;
        return o0;
    }

    /** m(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.d) self).a;
                    i0 = ((api.O0.a) o0).f3();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K2.d) self).a;
                    o0 = ((api.O0.a) o0).x1();
                    o0 = ((api.K2.d) self).i(arg1, o0);
                    block = 3; continue;
                case 2:
                    o0 = api.f7.q.m();
                case 3:
                    o1 = ((api.K2.d) self).d;
                    bridge.Runtime.lock(o1);
                case 4:
                    try {
                        o2 = ((api.K2.d) self).f;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    if (o2 == arg2) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o1);
                    return;
                case 7:
                    iA2 = 0;
                    arg2 = null;
                case 8:
                    try {
                        ((api.K2.d) self).f = arg2;
                        ((api.K2.d) self).g = arg2;
                        iA2 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(o1);
                    return;
                case 11:
                    try {
                        ((api.K2.d) self).n(arg1, o0);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o1);
                    return;
                case 13:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$d.$allocate();
        ((api.K2.d$d) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$e.$allocate();
        ((api.K2.d$e) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$f.$allocate();
        ((api.K2.d$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
