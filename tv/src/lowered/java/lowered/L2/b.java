package lowered.L2;

/** L2.b */
public final class b {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    public int j;
    /** LL2/c; */
    public Object k;

    /** <init>(Ljava/util/List;Ljava/lang/String;ILL2/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L2.b) self).e = arg1;
        ((api.L2.b) self).i = arg2;
        ((api.L2.b) self).j = arg3;
        ((api.L2.b) self).k = arg4;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L2.b) self).j;
        return i0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.b) self).i;
        return o0;
    }

    /** c()LL2/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.b) self).k;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.b) self).e;
        return o0;
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.L2.b) self).i = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.L2.b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.L2.b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.L2.b) self).j;
                    iA1 = ((api.L2.b) arg1).j;
                    if (i1 != iA1) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.L2.b) self).e = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L2.b) self).j;
        return i0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.L2.b) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "upstreams";
                    o2 = api.L2.b$b.e;
                    ((api.f3.b) arg1).e(o1, o0, o2);
                case 2:
                    o0 = "name";
                    o1 = ((api.L2.b) self).i;
                    ((api.f3.b) arg1).b(o0, o1);
                    i0 = ((api.L2.b) self).j;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.f3.b) arg1).g(o1, o0);
                    o0 = ((api.L2.b) self).k;
                    o0 = ((api.java.lang.Object) o0).$toString();
                    o1 = "type";
                    ((api.f3.b) arg1).b(o1, o0);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.b) self).i;
                    i1 = ((api.L2.b) self).j;
                    o2 = ((api.L2.b) self).k;
                    o3 = ((api.L2.b) self).e;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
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
                    o3 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "DnsServer(name=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = " id=";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o0 = " type=";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o0 = " upstreams=[";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o0 = "])";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    return o0;
            }
        }
    }
}
