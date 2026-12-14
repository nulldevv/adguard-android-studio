package lowered.l0;

/** l0.a */
public final class a {
    /** Ll0/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    public String a;
    /** Ljava/util/Map; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.l0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.l0.a$a) o0).$init(o1);
        api.l0.a.c = o0;
        o0 = api.C3.q.a;
        o1 = api.l0.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.l0.a.d = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.l0.a) self).a = arg1;
        ((api.l0.a) self).b = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l0.a) self).$init(arg1, arg2);
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.l0.a.d;
        return o0;
    }

    /** b(Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "predicate";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.l0.a) self).b;
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dirPath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.l0.a.c;
                    arg1 = api.l0.a$a.a(o0, arg1);
                    i0 = 1;
                    o0 = new char[i0];
                    i1 = 47;
                    i2 = 0;
                    o2 = null;
                    ((char[]) o0)[i2] = (char) i1;
                    arg1 = api.N8.o.e1(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "/";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = ((api.l0.a) self).b;
                    o1 = ((api.java.util.Map) o1).values();
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o10 = ((api.java.util.Iterator) o1).next();
                    o3 = o10;
                    o3 = bridge.Runtime.cast(o3, api.r4.i.class);
                    o4 = api.l0.a.c;
                    o3 = ((api.r4.i) o3).a();
                    o3 = api.l0.a$a.a(o4, o3);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i4 = api.N8.o.K(o3, arg1, i2, i4, o5);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 47;
                    i6 = 0;
                    o6 = null;
                    i5 = i0;
                    i3 = api.N8.o.b0(o3, i4, i5, i6, i7, o8);
                    i4 = -1;
                    if (i3 != i4) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o9).add(o10);
                    block = 1; continue;
                case 6:
                    return o9;
            }
        }
    }

    /** d(Ljava/lang/String;)Lr4/i; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "path";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.l0.a) self).b;
        o1 = api.l0.a.c;
        arg1 = api.l0.a$a.a(o1, arg1);
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.r4.i.class);
        return arg1;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l0.a) self).b;
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.r4.i.class);
                    i3 = ((api.r4.i) o3).b();
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l0.a) self).b;
        i0 = ((api.java.util.Map) o0).size();
        return i0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l0.a) self).a;
        return o0;
    }
}
