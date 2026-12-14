package lowered.K2;

/** K2.a */
public final class a {
    /** LK2/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.K2.a.$allocate();
        ((api.K2.a) o0).$init();
        api.K2.a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LK2/a;LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.a) arg1).g(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** b(LK2/a;LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.a) arg1).h(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** c(LK2/a;LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.a) arg1).i(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** d(LK2/a;LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.a) arg1).j(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** e(LK2/a$a;LK2/a$d;Ljava/lang/String;)LL2/d; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.K2.a$i.$allocate();
        ((api.K2.a$i) o0).$init(arg2, arg3, arg1);
        o1 = api.K2.a$h.$allocate();
        ((api.K2.a$h) o1).$init(arg2, arg3, arg1);
        arg2 = api.L2.d.$allocate();
        arg1 = ((api.K2.a$a) arg1).b();
        ((api.L2.d) arg2).$init(o0, o1, arg1, arg3);
        return arg2;
    }

    /** f(LK2/a$e;LK2/a$d;Ljava/util/Map;LK2/b;)LL2/a; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i6 = 0, i8 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = api.K2.a$k.$allocate();
                    ((api.K2.a$k) o2).$init(o1, o0);
                    o3 = api.K2.a$j.$allocate();
                    ((api.K2.a$j) o3).$init(o1, o0);
                    o4 = ((api.K2.a$e) arg1).f();
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.n6.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 10; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.K2.a$g.class);
                    o7 = ((api.K2.a$g) o6).a();
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 3:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 9; continue; }
                case 4:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o14 = arg3;
                    o9 = ((api.java.util.Map) o14).get(o8);
                    o9 = bridge.Runtime.cast(o9, api.K2.a$a.class);
                    if (o9 == null) { block = 6; continue; }
                case 5:
                    o10 = api.K2.a.a;
                    o8 = ((api.K2.a) o10).e(o9, o1, o8);
                    block = 7; continue;
                case 6:
                    i8 = 0;
                    o8 = null;
                case 7:
                    if (o8 == null) { block = 3; continue; }
                case 8:
                    ((api.java.util.Collection) o13).add(o8);
                    block = 3; continue;
                case 9:
                    o14 = arg3;
                    o7 = api.L2.e.$allocate();
                    o9 = ((api.K2.a$g) o6).e();
                    o10 = ((api.K2.a$g) o6).c();
                    i11 = ((api.K2.a$g) o6).b();
                    o6 = ((api.K2.a$g) o6).d();
                    o15 = arg4;
                    o12 = ((api.K2.b) o15).a(o6);
                    o8 = o7;
                    ((api.L2.e) o8).$init(o9, o10, i11, o12, o13);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 1; continue;
                case 10:
                    o7 = api.L2.a.$allocate();
                    i4 = ((api.K2.a$e) arg1).e();
                    o6 = ((api.K2.a$e) arg1).b();
                    o8 = ((api.K2.a$e) arg1).c();
                    o0 = o7;
                    o1 = o2;
                    o2 = o3;
                    o3 = o5;
                    o5 = o6;
                    o6 = o8;
                    ((api.L2.a) o0).$init(o1, o2, o3, i4, o5, o6);
                    return o7;
            }
        }
    }

    /** g(LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K2.a$d) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg4 = ((api.java.util.Map) arg1).get(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.K2.a$c.class);
                    if (arg4 == null) { block = 5; continue; }
                case 2:
                    arg4 = ((api.K2.a$c) arg4).a();
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg4;
                    block = 7; continue;
                case 5:
                    arg1 = ((api.java.util.Map) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.K2.a$c.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.K2.a$c) arg1).a();
                case 7:
                    return arg2;
            }
        }
    }

    /** h(LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K2.a$d) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg4 = ((api.java.util.Map) arg1).get(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.K2.a$c.class);
                    if (arg4 == null) { block = 5; continue; }
                case 2:
                    arg4 = ((api.K2.a$c) arg4).b();
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg4;
                    block = 7; continue;
                case 5:
                    arg1 = ((api.java.util.Map) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.K2.a$c.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.K2.a$c) arg1).b();
                case 7:
                    return arg2;
            }
        }
    }

    /** i(LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K2.a$d) arg1).b();
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.java.util.Map) arg1).get(oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    arg2 = 0;
                    oA2 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg4 = ((api.java.util.Map) arg1).get(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.K2.a$c.class);
                    if (arg4 == null) { block = 5; continue; }
                case 2:
                    arg4 = ((api.K2.a$c) arg4).a();
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA2 = arg4;
                    block = 7; continue;
                case 5:
                    arg1 = ((api.java.util.Map) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.K2.a$c.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.K2.a$c) arg1).a();
                case 7:
                    return oA2;
            }
        }
    }

    /** j(LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K2.a$d) arg1).b();
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.java.util.Map) arg1).get(oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    arg2 = 0;
                    oA2 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg4 = ((api.java.util.Map) arg1).get(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.K2.a$c.class);
                    if (arg4 == null) { block = 5; continue; }
                case 2:
                    arg4 = ((api.K2.a$c) arg4).b();
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA2 = arg4;
                    block = 7; continue;
                case 5:
                    arg1 = ((api.java.util.Map) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.K2.a$c.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.K2.a$c) arg1).b();
                case 7:
                    return oA2;
            }
        }
    }

    /** k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LK2/b;La3/c;)Ljava/util/List; */
    public static Object k(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "providersJson";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "localizationsJson";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "featuresJson";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "resolver";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = "jsonSerializer";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    o0 = api.d3.a.$allocate();
                    o1 = api.K2.a$e.g;
                    ((api.d3.a) o0).$init(o1);
                    arg1 = ((api.a3.c) arg5).a(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = api.K2.a$d.c;
                    arg2 = ((api.a3.c) arg5).a(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.K2.a$d.class);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 4:
                    o0 = api.d3.a.$allocate();
                    o1 = api.K2.a$a.e;
                    ((api.d3.a) o0).$init(o1);
                    arg3 = ((api.a3.c) arg5).a(arg3, o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.List.class);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 6:
                    iA5 = 10;
                    i0 = api.n6.q.x(arg3, iA5);
                    i0 = api.n6.L.d(i0);
                    i1 = 16;
                    i0 = api.H6.l.c(i0, i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init(i0);
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.K2.a$a.class);
                    o2 = ((api.K2.a$a) o2).d();
                    ((api.java.util.Map) o1).put(o2, o0);
                    block = 7; continue;
                case 9:
                    arg3 = api.java.util.ArrayList.$allocate();
                    iA5 = api.n6.q.x(arg1, iA5);
                    ((api.java.util.ArrayList) arg3).$init(iA5);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    iA5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA5 == 0) { block = 12; continue; }
                case 11:
                    arg5 = ((api.java.util.Iterator) arg1).next();
                    arg5 = bridge.Runtime.cast(arg5, api.K2.a$e.class);
                    o0 = api.K2.a.a;
                    arg5 = ((api.K2.a) o0).f(arg5, arg2, o1, arg4);
                    ((api.java.util.Collection) arg3).add(arg5);
                    block = 10; continue;
                case 12:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    arg2 = ((api.java.lang.Iterable) arg3).iterator();
                case 13:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 16; continue; }
                case 14:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg4 = arg3;
                    arg4 = bridge.Runtime.cast(arg4, api.L2.a.class);
                    arg4 = ((api.L2.a) arg4).f();
                    iA4 = api.A2.g.a(arg4);
                    if (iA4 == 0) { block = 13; continue; }
                case 15:
                    ((api.java.util.Collection) arg1).add(arg3);
                    block = 13; continue;
                case 16:
                    return arg1;
            }
        }
    }
}
