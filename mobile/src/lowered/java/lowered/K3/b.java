package lowered.K3;

/** K3.b */
public final class b {
    /** LK3/b$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** LK3/c; */
    public Object a;
    /** LK3/e; */
    public Object b;
    /** Ljava/util/Map; */
    public volatile Object c;
    /** Ljava/util/Set; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K3.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K3.b$a) o0).$init(o1);
        api.K3.b.e = o0;
        o0 = api.C3.q.a;
        o1 = api.K3.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.K3.b.f = o0;
        return;
    }

    /** <init>(LK3/c;LK3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.K3.b) self).a = arg1;
                    ((api.K3.b) self).b = arg2;
                    o0 = api.f7.L.h();
                    ((api.K3.b) self).c = o0;
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.K3.b) self).d = o0;
                    i0 = ((api.K3.e) arg2).b();
                    i1 = ((api.K3.c) arg1).e();
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = api.K3.b.f;
                    i2 = ((api.K3.c) arg1).e();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Slot config version changed (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = " -> ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o0 = "), clearing assignments";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).info(o0);
                    ((api.K3.e) arg2).e();
                    iA1 = ((api.K3.c) arg1).e();
                    ((api.K3.e) arg2).c(iA1);
                    block = 3; continue;
                case 2:
                    ((api.K3.b) self).f();
                case 3:
                    return;
            }
        }
    }

    /** a(I)Ljava/lang/String; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K3.b) self).a;
                    oA1 = ((api.K3.c) o0).b(arg1);
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.K3.b) self).c;
                    oA1 = ((api.K3.g) oA1).d();
                    oA1 = ((api.java.util.Map) o1).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.K3.a.class);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.K3.a) oA1).c();
                case 4:
                    return o0;
            }
        }
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K3.b) self).a;
                    o0 = ((api.K3.c) o0).c();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.K3.g.class);
                    o4 = ((api.K3.b) self).c;
                    o3 = ((api.K3.g) o3).d();
                    i3 = ((api.java.util.Map) o4).containsKey(o3);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.f7.L.h();
                    return o0;
                case 6:
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    i0 = api.f7.L.d(i0);
                    i2 = 16;
                    i0 = api.z7.l.c(i0, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.K3.g.class);
                    o3 = api.K3.c.f;
                    o4 = ((api.K3.b) self).a;
                    o5 = ((api.K3.g) o1).d();
                    i4 = ((api.K3.c) o4).d(o5);
                    o3 = ((api.K3.c$a) o3).a(i4);
                    o1 = ((api.K3.g) o1).d();
                    o1 = api.e7.t.a(o3, o1);
                    o3 = ((api.e7.n) o1).c();
                    o1 = ((api.e7.n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 7; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** c(LK3/i;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "response";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.K3.b) self).c;
                    o1 = ((api.K3.b) self).a;
                    o1 = ((api.K3.c) o1).c();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.K3.g.class);
                    o5 = ((api.K3.g) o4).d();
                    i5 = ((api.java.util.Map) o0).containsKey(o5);
                    if (i5 != 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.K3.b) self).d;
                    o4 = ((api.K3.g) o4).d();
                    i4 = ((api.java.util.Set) o5).contains(o4);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 5:
                    o0 = api.f7.L.w(o0);
                    o1 = ((api.java.util.List) o2).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.K3.g.class);
                    o3 = ((api.K3.b) self).a;
                    o4 = ((api.K3.g) o2).d();
                    i3 = ((api.K3.c) o3).d(o4);
                    o4 = api.K3.c.f;
                    o4 = ((api.K3.c$a) o4).a(i3);
                    o5 = ((api.K3.i) arg1).a();
                    o5 = ((api.java.util.Map) o5).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.K3.j.class);
                    o6 = " (slot ";
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    o3 = api.K3.b.f;
                    o2 = ((api.K3.g) o2).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "No assignment for ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o2 = "), using default";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o3).debug(o2);
                    block = 6; continue;
                case 9:
                    o7 = ((api.K3.j) o5).a();
                    o8 = ((api.K3.g) o2).d();
                    i7 = api.kotlin.jvm.internal.p.b(o7, o8);
                    if (i7 != 0) { block = 11; continue; }
                case 10:
                    o3 = api.K3.b.f;
                    o2 = ((api.K3.g) o2).d();
                    o5 = ((api.K3.j) o5).a();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Experiment name mismatch for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ": expected ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = ", got ";
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o3).warn(o2);
                    block = 6; continue;
                case 11:
                    o7 = ((api.K3.j) o5).b();
                    o8 = ((api.K3.g) o2).d();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = "-";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    o7 = api.N8.o.s0(o7, o8);
                    o8 = ((api.K3.g) o2).b(o7);
                    if (o8 != null) { block = 13; continue; }
                case 12:
                    o3 = api.K3.b.f;
                    o4 = ((api.K3.j) o5).b();
                    o2 = ((api.K3.g) o2).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown variant \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o6 = "\' (version_name=\'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "\') for ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ", not pinning";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o3).warn(o2);
                    block = 6; continue;
                case 13:
                    o7 = api.K3.a.$allocate();
                    o8 = ((api.K3.g) o2).d();
                    o9 = ((api.K3.j) o5).b();
                    ((api.K3.a) o7).$init(o8, o9, i3);
                    o3 = ((api.K3.g) o2).d();
                    ((api.java.util.Map) o0).put(o3, o7);
                    o3 = ((api.K3.b) self).b;
                    ((api.K3.e) o3).a(o7);
                    o3 = api.K3.b.f;
                    o2 = ((api.K3.g) o2).d();
                    o5 = ((api.K3.j) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Pinned ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o2 = " -> ";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o3).info(o2);
                    block = 6; continue;
                case 14:
                    ((api.K3.b) self).c = o0;
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "variantName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.K3.b) self).a;
                    i0 = ((api.K3.c) o0).d(arg1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg2 = api.K3.b.f;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot force-pin: experiment \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\' not found in slot config";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).warn(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "-";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.K3.a.$allocate();
                    ((api.K3.a) o1).$init(arg1, arg2, i0);
                    o2 = ((api.K3.b) self).b;
                    ((api.K3.e) o2).a(o1);
                    o2 = ((api.K3.b) self).d;
                    ((api.java.util.Set) o2).add(arg1);
                    o2 = ((api.K3.b) self).c;
                    o1 = api.e7.t.a(arg1, o1);
                    o1 = api.f7.L.n(o2, o1);
                    ((api.K3.b) self).c = o1;
                    o1 = api.K3.b.f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Force-pinned ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " -> ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg1 = " (slot ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).info(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** e(Ljava/lang/String;)LK3/h; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.K3.b) self).c;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.K3.a.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.K3.b) self).a;
                    o2 = ((api.K3.c) o2).a(arg1);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.K3.a) o0).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "-";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = api.N8.o.s0(o0, arg1);
                    arg1 = ((api.K3.g) o2).b(arg1);
                    return arg1;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.K3.b) self).a;
                    o1 = ((api.K3.c) o1).c();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.K3.g.class);
                    o3 = ((api.K3.b) self).a;
                    o4 = ((api.K3.g) o2).d();
                    i3 = ((api.K3.c) o3).d(o4);
                    o4 = ((api.K3.b) self).b;
                    o3 = ((api.K3.e) o4).d(i3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o4 = ((api.K3.a) o3).a();
                    o2 = ((api.K3.g) o2).d();
                    i2 = api.kotlin.jvm.internal.p.b(o4, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = ((api.K3.a) o3).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    o2 = api.K3.b.f;
                    o4 = ((api.K3.a) o3).a();
                    o3 = ((api.K3.a) o3).c();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Loaded pinned assignment: ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " -> ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.n) o2).debug(o3);
                    block = 1; continue;
                case 5:
                    ((api.K3.b) self).c = o0;
                    return;
            }
        }
    }
}
