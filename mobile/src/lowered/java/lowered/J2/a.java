package lowered.J2;

/** J2.a */
public final class a {
    /** LF5/f; */
    public Object e;
    /** La1/a; */
    public Object f;
    /** LD1/a; */
    public Object g;

    /** <init>(LF5/f;La1/a;LD1/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "app-language";
        ((api.M5.b) self).$init(arg4, o0, arg5);
        ((api.J2.a) self).e = arg1;
        ((api.J2.a) self).f = arg2;
        ((api.J2.a) self).g = arg3;
        return;
    }

    /** m(LJ2/a;)La1/a; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.J2.a) arg1).f;
        return arg1;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J2.a) self).k();
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J2.a$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.J2.a$a.class);
        ((api.J2.a) self).l(arg1, arg2);
        return;
    }

    /** k()LJ2/a$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        o0 = ((api.J2.a) self).g;
        o6 = ((api.D1.a) o0).q();
        o0 = ((api.J2.a) self).f;
        o2 = ((api.a1.a) o0).e();
        o0 = ((api.J2.a) self).f;
        i3 = ((api.a1.a) o0).J3();
        o0 = ((api.J2.a) self).g;
        o5 = ((api.D1.a) o0).o();
        o0 = ((api.J2.a) self).f;
        o4 = ((api.a1.a) o0).C2();
        o0 = api.J2.a$a.$allocate();
        o1 = o0;
        ((api.J2.a$a) o1).$init(o2, i3, o4, o5, o6);
        return o0;
    }

    /** l(LJ2/a$a;LJ2/a$a;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = "configuration";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = ((api.J2.a) self).g;
        arg1 = ((api.D1.a) arg1).q();
        ((api.J2.a$a) arg2).i(arg1);
        arg1 = ((api.J2.a) self).f;
        arg1 = ((api.a1.a) arg1).e();
        ((api.J2.a$a) arg2).j(arg1);
        arg1 = ((api.J2.a) self).f;
        iA1 = ((api.a1.a) arg1).J3();
        ((api.J2.a$a) arg2).g(iA1);
        arg1 = ((api.J2.a) self).g;
        arg1 = ((api.D1.a) arg1).o();
        ((api.J2.a$a) arg2).f(arg1);
        arg1 = ((api.J2.a) self).f;
        arg1 = ((api.a1.a) arg1).C2();
        ((api.J2.a$a) arg2).h(arg1);
        return;
    }

    /** n()Ljava/lang/Integer; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J2.a) self).e;
                    o0 = ((api.F5.f) o0).b();
                    o0 = ((api.F5.e) o0).a();
                    o1 = ((api.J2.a) self).e;
                    o1 = ((api.F5.f) o1).b();
                    o1 = ((api.F5.e) o1).c();
                    o2 = ((api.J2.a) self).g;
                    o2 = ((api.D1.a) o2).q();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = 1;
                    i5 = api.N8.o.x(o3, o1, i4);
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.N8.o.x(o3, o0, i4);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    o0 = ((api.J2.a) self).g;
                    o0 = ((api.D1.a) o0).q();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    return o0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.b) self).f();
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.J2.a$a.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = ((api.J2.a$a) o0).c();
                    o3 = ((api.J2.a) self).f;
                    o3 = ((api.a1.a) o3).C2();
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.M5.b) self).f();
                    ((api.Y4.a) o1).e(o0);
                    o1 = api.e7.E.a;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    ((api.M5.b) self).j();
                case 8:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "languageCode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).g();
        o1 = api.J2.a$b.$allocate();
        ((api.J2.a$b) o1).$init(self, arg1);
        ((api.f5.a) o0).d(o1);
        return;
    }
}
