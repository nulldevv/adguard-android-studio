package lowered.U3;

/** U3.d */
public final class d {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    public String b;
    /** LU3/c$d; */
    public Object c;
    public int d;
    public int e;
    /** Ljava/util/List; */
    public Object f;
    /** Ljava/util/HashMap; */
    public Object g;
    /** Ljava/util/ArrayList; */
    public Object h;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "print";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.U3.d) self).a = arg1;
        arg1 = api.U3.c$d.Center;
        ((api.U3.d) self).c = arg1;
        iA1 = 1;
        ((api.U3.d) self).d = iA1;
        ((api.U3.d) self).e = iA1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.U3.d) self).f = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.U3.d) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.U3.d) self).h = arg1;
        return;
    }

    /** a(Ljava/util/List;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = ((api.U3.d) self).g;
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.String) o2).length();
                    i5 = ((api.U3.d) self).d;
                    i2 = i2 + i5;
                    i5 = ((api.U3.d) self).e;
                    i2 = i2 + i5;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    if (i4 >= i2) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o4 = ((api.U3.d) self).g;
                    ((api.java.util.Map) o4).put(o1, o2);
                case 7:
                    i1 = i3;
                    block = 1; continue;
                case 8:
                    o0 = ((api.U3.d) self).h;
                    o1 = api.U3.c$b$a.$allocate();
                    ((api.U3.c$b$a) o1).$init(arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U3.d) self).e;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U3.d) self).d;
        return i0;
    }

    /** d()Ljava/util/HashMap; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U3.d) self).g;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U3.d) self).h;
                    o1 = ((api.U3.d) self).f;
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    o1 = ((api.U3.d) self).f;
                    i1 = ((api.java.util.List) o1).size();
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i1) { block = 6; continue; }
                case 5:
                    o4 = "";
                    ((api.java.util.ArrayList) o2).add(o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    o1 = api.U3.c$b$a.$allocate();
                    ((api.U3.c$b$a) o1).$init(o2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0;
        o0 = ((api.U3.d) self).a;
        o7 = api.U3.c.$allocate();
        o2 = ((api.U3.d) self).b;
        o3 = ((api.U3.d) self).c;
        o4 = api.U3.c$c.$allocate();
        o1 = ((api.U3.d) self).f;
        o5 = ((api.U3.d) self).h;
        o6 = ((api.U3.d) self).g;
        ((api.U3.c$c) o4).$init(o1, o5, o6);
        i5 = ((api.U3.d) self).d;
        i6 = ((api.U3.d) self).e;
        o1 = o7;
        ((api.U3.c) o1).$init(o2, o3, o4, i5, i6);
        o1 = ((api.U3.c) o7).f();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** g(Ljava/util/List;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.U3.d) self).f = arg1;
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.U3.d) self).b = arg1;
        return;
    }
}
