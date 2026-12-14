package lowered.Q;

/** Q.c */
public final class c {
    /** LX3/c; */
    public Object a;

    /** <init>(LX3/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q.c) self).a = arg1;
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "dnsFilters";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o2 = ((api.e7.n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    o3 = api.T.a.$allocate();
                    o15 = api.T.b.$allocate();
                    o4 = ((api.o1.b) o2).a();
                    i5 = ((api.p1.a) o4).e();
                    o4 = ((api.o1.b) o2).a();
                    i6 = ((api.p1.a) o4).b();
                    o4 = ((api.o1.b) o2).a();
                    o7 = ((api.p1.a) o4).h();
                    o4 = ((api.o1.b) o2).a();
                    o8 = ((api.p1.a) o4).a();
                    o4 = ((api.o1.b) o2).a();
                    o9 = ((api.p1.a) o4).m();
                    o4 = ((api.o1.b) o2).a();
                    o4 = ((api.p1.a) o4).c();
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.lang.Enum) o4).name();
                case 4:
                    o10 = o4;
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                    block = 4; continue;
                case 6:
                    o4 = ((api.o1.b) o2).a();
                    o11 = ((api.p1.a) o4).k();
                    o4 = ((api.o1.b) o2).a();
                    o12 = ((api.p1.a) o4).d();
                    o4 = ((api.o1.b) o2).a();
                    o13 = ((api.p1.a) o4).l();
                    o4 = ((api.o1.b) o2).a();
                    o14 = ((api.p1.a) o4).g();
                    o4 = ((api.o1.b) o2).c();
                    i4 = ((api.o1.a) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    arg1 = o0;
                    o0 = o15;
                    o15 = o16;
                    ((api.T.b) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    o4 = api.Q.a.a;
                    i2 = ((api.o1.b) o2).b();
                    o2 = ((api.Q.a) o4).a(i2);
                    ((api.T.a) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = arg1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** b(Lz1/g;Ljava/lang/String;Ljava/lang/String;)LC/a; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        long l7 = 0L;
        o0 = "info";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sourceContent";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "metaContent";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o1 = api.C.a.n;
        o2 = ((api.Q.c) self).a;
        o3 = ((api.z1.g) arg1).f();
        i4 = ((api.z1.g) arg1).a();
        l7 = ((api.z1.g) arg1).b();
        o5 = arg2;
        o6 = arg3;
        arg1 = ((api.C.a$a) o1).b(o2, o3, i4, o5, o6, l7);
        return arg1;
    }

    /** c(Ljava/util/List;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "filters";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o2 = ((api.e7.n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    o3 = api.V.a.$allocate();
                    o15 = api.V.b.$allocate();
                    o4 = ((api.p1.d) o2).a();
                    i5 = ((api.p1.a) o4).e();
                    o4 = ((api.p1.d) o2).a();
                    i6 = ((api.p1.a) o4).b();
                    o4 = ((api.p1.d) o2).a();
                    o7 = ((api.p1.a) o4).h();
                    o4 = ((api.p1.d) o2).a();
                    o8 = ((api.p1.a) o4).a();
                    o4 = ((api.p1.d) o2).a();
                    o9 = ((api.p1.a) o4).m();
                    o4 = ((api.p1.d) o2).a();
                    o4 = ((api.p1.a) o4).c();
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.lang.Enum) o4).name();
                case 4:
                    o10 = o4;
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                    block = 4; continue;
                case 6:
                    o4 = ((api.p1.d) o2).a();
                    o11 = ((api.p1.a) o4).k();
                    o4 = ((api.p1.d) o2).a();
                    o12 = ((api.p1.a) o4).d();
                    o4 = ((api.p1.d) o2).a();
                    o13 = ((api.p1.a) o4).l();
                    o4 = ((api.p1.d) o2).a();
                    o14 = ((api.p1.a) o4).g();
                    o4 = ((api.p1.d) o2).c();
                    i4 = ((api.p1.b) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = ((api.p1.d) o2).c();
                    i4 = ((api.p1.b) o4).c();
                    o17 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    arg1 = o0;
                    o0 = o15;
                    o15 = o16;
                    o16 = o17;
                    ((api.V.b) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    o4 = api.Q.a.a;
                    i2 = ((api.p1.d) o2).b();
                    o2 = ((api.Q.a) o4).b(i2);
                    ((api.V.a) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = arg1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** d(Ljava/util/List;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i5 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "namedExtensionList";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.U.a.$allocate();
                    o4 = api.U.b.$allocate();
                    i5 = ((api.C.a) o2).b();
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    o6 = ((api.C.a) o2).g();
                    l7 = ((api.C.a) o2).c();
                    o7 = api.java.lang.Long.valueOf(l7);
                    ((api.U.b) o4).$init(o1, o5, o6, o7);
                    o5 = api.Q.a.a;
                    o6 = ((api.Q.a) o5).c(o1);
                    o1 = ((api.Q.a) o5).d(o1);
                    ((api.U.a) o3).$init(o4, o6, o1);
                    o1 = api.e7.t.a(o3, o2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
