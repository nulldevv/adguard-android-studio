package lowered.org.jsoup.parser;

/** org.jsoup.parser.m */
public abstract class m {
    /** Lorg/jsoup/parser/g; */
    public Object a;
    /** Lorg/jsoup/parser/a; */
    public Object b;
    /** Lorg/jsoup/parser/k; */
    public Object c;
    /** Ll9/f; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;
    public String f;
    /** Lorg/jsoup/parser/i; */
    public Object g;
    /** Lorg/jsoup/parser/f; */
    public Object h;
    /** Lorg/jsoup/parser/i$h; */
    public Object i;
    /** Lorg/jsoup/parser/i$g; */
    public Object j;

    /** b()Lorg/jsoup/parser/f; */
    public abstract Object b();

    /** f(Lorg/jsoup/parser/i;)Z */
    public abstract boolean f(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.org.jsoup.parser.i$h.$allocate();
        ((api.org.jsoup.parser.i$h) o0).$init();
        ((api.org.jsoup.parser.m) self).i = o0;
        o0 = api.org.jsoup.parser.i$g.$allocate();
        ((api.org.jsoup.parser.i$g) o0).$init();
        ((api.org.jsoup.parser.m) self).j = o0;
        return;
    }

    /** a()Ll9/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.m) self).e;
                    i0 = i0 + -1;
                    o0 = ((api.java.util.ArrayList) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.l9.h.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).a;
                    o0 = ((api.org.jsoup.parser.g) o0).a();
                    i1 = ((api.org.jsoup.parser.e) o0).a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.org.jsoup.parser.d.$allocate();
                    o2 = ((api.org.jsoup.parser.m) self).b;
                    i2 = ((api.org.jsoup.parser.a) o2).H();
                    ((api.org.jsoup.parser.d) o1).$init(i2, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        o0 = "String input must not be null";
        api.j9.d.k(arg1, o0);
        o0 = "BaseURI must not be null";
        api.j9.d.k(arg2, o0);
        o0 = api.l9.f.$allocate();
        ((api.l9.f) o0).$init(arg2);
        ((api.org.jsoup.parser.m) self).d = o0;
        ((api.l9.f) o0).S0(arg3);
        ((api.org.jsoup.parser.m) self).a = arg3;
        o0 = ((api.org.jsoup.parser.g) arg3).e();
        ((api.org.jsoup.parser.m) self).h = o0;
        o0 = api.org.jsoup.parser.a.$allocate();
        ((api.org.jsoup.parser.a) o0).$init$2(arg1);
        ((api.org.jsoup.parser.m) self).b = o0;
        iA1 = 0;
        arg1 = null;
        ((api.org.jsoup.parser.m) self).g = arg1;
        arg1 = api.org.jsoup.parser.k.$allocate();
        o0 = ((api.org.jsoup.parser.m) self).b;
        arg3 = ((api.org.jsoup.parser.g) arg3).a();
        ((api.org.jsoup.parser.k) arg1).$init(o0, arg3);
        ((api.org.jsoup.parser.m) self).c = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        iA3 = 32;
        ((api.java.util.ArrayList) arg1).$init(iA3);
        ((api.org.jsoup.parser.m) self).e = arg1;
        ((api.org.jsoup.parser.m) self).f = arg2;
        return;
    }

    /** e(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.org.jsoup.parser.m) self).d(arg1, arg2, arg3);
        ((api.org.jsoup.parser.m) self).j();
        arg1 = ((api.org.jsoup.parser.m) self).b;
        ((api.org.jsoup.parser.a) arg1).d();
        iA1 = 0;
        arg1 = null;
        ((api.org.jsoup.parser.m) self).b = arg1;
        ((api.org.jsoup.parser.m) self).c = arg1;
        ((api.org.jsoup.parser.m) self).e = arg1;
        arg1 = ((api.org.jsoup.parser.m) self).d;
        return arg1;
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).g;
                    o1 = ((api.org.jsoup.parser.m) self).j;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.i$g.$allocate();
                    ((api.org.jsoup.parser.i$g) o0).$init();
                    arg1 = ((api.org.jsoup.parser.i$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.m) self).f(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.org.jsoup.parser.i$i) o1).E();
                    arg1 = ((api.org.jsoup.parser.i$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.m) self).f(arg1);
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).i;
                    o1 = ((api.org.jsoup.parser.m) self).g;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.i$h.$allocate();
                    ((api.org.jsoup.parser.i$h) o0).$init();
                    arg1 = ((api.org.jsoup.parser.i$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.m) self).f(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.org.jsoup.parser.i$h) o0).E();
                    arg1 = ((api.org.jsoup.parser.i$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.m) self).f(arg1);
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;Ll9/b;)Z */
    public static int i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).i;
                    o1 = ((api.org.jsoup.parser.m) self).g;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.i$h.$allocate();
                    ((api.org.jsoup.parser.i$h) o0).$init();
                    arg1 = ((api.org.jsoup.parser.i$h) o0).G(arg1, arg2);
                    iA1 = ((api.org.jsoup.parser.m) self).f(arg1);
                    return iA1;
                case 2:
                    ((api.org.jsoup.parser.i$h) o0).E();
                    ((api.org.jsoup.parser.i$h) o0).G(arg1, arg2);
                    iA1 = ((api.org.jsoup.parser.m) self).f(o0);
                    return iA1;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.m) self).c;
                    o1 = api.org.jsoup.parser.i$j.EOF;
                case 1:
                    o2 = ((api.org.jsoup.parser.k) o0).u();
                    ((api.org.jsoup.parser.m) self).f(o2);
                    ((api.org.jsoup.parser.i) o2).m();
                    o2 = ((api.org.jsoup.parser.i) o2).a;
                    if (o2 != o1) { block = 1; continue; }
                case 2:
                    return;
            }
        }
    }
}
