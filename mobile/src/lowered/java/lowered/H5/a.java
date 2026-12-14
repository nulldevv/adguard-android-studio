package lowered.H5;

/** H5.a */
public final class a {
    /** [Ljava/lang/String; */
    public String[] a;
    public String b;
    /** LN8/k; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o25 = null;
        int i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o15 = "|";
        o16 = "^";
        o1 = "?";
        o2 = ".";
        o3 = "+";
        o4 = "[";
        o5 = "]";
        o6 = "(";
        o7 = ")";
        o8 = "{";
        o9 = "}";
        o10 = "#";
        o11 = " ";
        o12 = "\\";
        o13 = "$";
        o14 = "*";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16};
        ((api.H5.a) o0).a = o1;
        i24 = 62;
        i25 = 0;
        o25 = null;
        o18 = "";
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        i22 = 0;
        o22 = null;
        i23 = 0;
        o23 = null;
        o17 = o1;
        o1 = api.f7.i.e0(o17, o18, o19, o20, i21, o22, o23, i24, o25);
        ((api.H5.a) o0).b = o1;
        o1 = api.N8.k.$allocate();
        o2 = "(set-cookie|cookie|authorization):.*";
        o3 = api.N8.m.IGNORE_CASE;
        ((api.N8.k) o1).$init(o2, o3);
        ((api.H5.a) o0).c = o1;
        o1 = "auth";
        o2 = "@uth";
        o3 = api.e7.t.a(o1, o2);
        o1 = "token";
        o2 = "t0ken";
        o4 = api.e7.t.a(o1, o2);
        o1 = "password";
        o2 = "p@ssword";
        o5 = api.e7.t.a(o1, o2);
        o1 = "secret";
        o2 = "s3cret";
        o6 = api.e7.t.a(o1, o2);
        o1 = "credential";
        o2 = "cred3ntial";
        o7 = api.e7.t.a(o1, o2);
        o1 = "bearer";
        o2 = "be@rer";
        o8 = api.e7.t.a(o1, o2);
        o1 = new api.e7.n[] {(api.e7.n) o3, (api.e7.n) o4, (api.e7.n) o5, (api.e7.n) o6, (api.e7.n) o7, (api.e7.n) o8};
        o1 = api.f7.q.p(o1);
        ((api.H5.a) o0).d = o1;
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.N8.k.$allocate();
                    o2 = api.H5.b.a;
                    o2 = ((api.H5.b) o2).a();
                    ((api.N8.k) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    arg1 = api.N8.k.c(o1, arg1, i2, i3, o0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.N8.i) arg1).getValue();
                case 4:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.H5.a) self).c;
                    i0 = ((api.N8.k) o0).a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.H5.a) self).c;
                    o1 = "$1: [stripped]";
                    arg1 = ((api.N8.k) o0).f(arg1, o1);
                case 2:
                    o0 = ((api.H5.a) self).d;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = 1;
                    arg1 = api.N8.o.C(arg1, o2, o1, i3);
                    block = 3; continue;
                case 5:
                    return arg1;
            }
        }
    }
}
