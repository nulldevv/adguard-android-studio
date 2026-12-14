package lowered.l9;

/** l9.f$a */
public final class f$a {
    /** Ll9/i$c; */
    public Object e;
    /** Ljava/nio/charset/Charset; */
    public Object i;
    /** Ljava/lang/ThreadLocal; */
    public Object j;
    /** Ll9/i$b; */
    public Object k;
    public boolean l;
    public boolean m;
    public int n;
    /** Ll9/f$a$a; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.l9.i$c.base;
        ((api.l9.f$a) self).e = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        ((api.l9.f$a) self).j = o0;
        i0 = 1;
        ((api.l9.f$a) self).l = i0;
        i1 = 0;
        o1 = null;
        ((api.l9.f$a) self).m = i1;
        ((api.l9.f$a) self).n = i0;
        o0 = api.l9.f$a$a.html;
        ((api.l9.f$a) self).o = o0;
        o0 = "UTF8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        ((api.l9.f$a) self).c(o0);
        return;
    }

    /** a()Ljava/nio/charset/Charset; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.f$a) self).i;
        return o0;
    }

    /** b(Ljava/lang/String;)Ll9/f$a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.java.nio.charset.Charset.forName(arg1);
        ((api.l9.f$a) self).c(arg1);
        return self;
    }

    /** c(Ljava/nio/charset/Charset;)Ll9/f$a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.l9.f$a) self).i = arg1;
        return self;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.f$a) self).d();
        return o0;
    }

    /** d()Ll9/f$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.l9.f$a.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o1 = ((api.l9.f$a) self).i;
                    o1 = ((api.java.nio.charset.Charset) o1).name();
                    ((api.l9.f$a) o0).b(o1);
                    o1 = ((api.l9.f$a) self).e;
                    o1 = ((api.java.lang.Enum) o1).name();
                    o1 = api.l9.i$c.valueOf(o1);
                    ((api.l9.f$a) o0).e = o1;
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e()Ljava/nio/charset/CharsetEncoder; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.f$a) self).j;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.charset.CharsetEncoder.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.l9.f$a) self).i();
                case 3:
                    return o0;
            }
        }
    }

    /** f()Ll9/i$c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.f$a) self).e;
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.f$a) self).n;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.f$a) self).m;
        return i0;
    }

    /** i()Ljava/nio/charset/CharsetEncoder; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l9.f$a) self).i;
        o0 = ((api.java.nio.charset.Charset) o0).newEncoder();
        o1 = ((api.l9.f$a) self).j;
        ((api.java.lang.ThreadLocal) o1).set(o0);
        o1 = ((api.java.nio.charset.CharsetEncoder) o0).charset();
        o1 = ((api.java.nio.charset.Charset) o1).name();
        o1 = api.l9.i$b.byName(o1);
        ((api.l9.f$a) self).k = o1;
        return o0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.f$a) self).l;
        return i0;
    }

    /** k()Ll9/f$a$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.f$a) self).o;
        return o0;
    }

    /** l(Ll9/f$a$a;)Ll9/f$a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        ((api.l9.f$a) self).o = arg1;
        return self;
    }
}
