package lowered.W2;

/** W2.c */
public final class c {
    public String a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "iconsLink";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "domainsWithCompanies";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.W2.c) self).a = arg1;
                    ((api.W2.c) self).b = arg2;
                    arg1 = ((api.java.util.Map) arg2).values();
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(arg1, i0);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.t1.c.class);
                    o1 = ((api.t1.c) o0).e();
                    o0 = api.e7.t.a(o1, o0);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.L.s(arg2);
                    ((api.W2.c) self).c = arg1;
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Le7/n; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.W2.c) self).h(arg1);
                    if (o1 == null) { block = 12; continue; }
                case 1:
                    iA1 = 1;
                    o2 = new char[iA1];
                    iA1 = 46;
                    ((char[]) o2)[i0] = (char) iA1;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.N8.o.C0(o1, o2, i3, i4, i5, o6);
                    if (arg1 == null) { block = 12; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) arg1).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 3:
                    i2 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) arg1).listIterator(i2);
                case 4:
                    i2 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.ListIterator) arg1).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.f7.q.n0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 4; continue;
                case 7:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 4; continue;
                case 8:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.W2.c) self).b;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.t1.c.class);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    arg1 = api.e7.t.a(o0, o1);
                    return arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/HashMap;Lc1/a;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "apps";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.h.d$d.class);
                    o1 = ((api.h.d$d) o1).b();
                    o2 = ((api.c1.a) arg2).c();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.d$d.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg3 = ((api.c1.a) arg2).c();
                    o0 = ((api.java.util.Map) arg1).get(arg3);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.W2.a.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l3 = 0L;
                    o1 = o0;
                    ((api.W2.a) o1).$init(o2, l3, l5, l7);
                    ((api.java.util.Map) arg1).put(arg3, o0);
                case 9:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.W2.a.class);
                    l2 = ((api.c1.a) arg2).a();
                    l4 = ((api.c1.a) arg2).b();
                    l6 = ((api.c1.a) arg2).d();
                    ((api.W2.a) o1).e(l2, l4, l6);
                    return;
            }
        }
    }

    /** c(Ljava/util/HashMap;Lc1/b;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        long l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.c1.b) arg2).c();
                    o1 = ((api.java.util.Map) arg1).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.W2.g.$allocate();
                    o3 = ((api.c1.b) arg2).d();
                    o4 = ((api.c1.b) arg2).c();
                    o2 = ((api.c1.b) arg2).f();
                    o5 = ((api.W2.c) self).g(o2);
                    l8 = 0L;
                    l10 = 0L;
                    l6 = 0L;
                    o2 = o1;
                    ((api.W2.g) o2).$init(o3, o4, o5, l6, l8, l10);
                    ((api.java.util.Map) arg1).put(o0, o1);
                case 2:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.W2.g.class);
                    l3 = ((api.c1.b) arg2).a();
                    l5 = ((api.c1.b) arg2).b();
                    l7 = ((api.c1.b) arg2).e();
                    ((api.W2.g) o2).g(l3, l5, l7);
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    o1 = "?domain=www.";
                    o2 = "?domain=";
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    arg1 = api.N8.o.E(o0, o1, o2, i3, i4, o5);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)Lt1/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.W2.c) self).c;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.t1.c.class);
        return arg1;
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "//";
        i1 = 0;
        o1 = null;
        i2 = 2;
        arg1 = api.N8.o.Q0(arg1, o0, o1, i2, o1);
        o0 = "/";
        arg1 = api.N8.o.Y0(arg1, o0, o1, i2, o1);
        return arg1;
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.x5.y.a;
        o1 = ((api.W2.c) self).a;
        o2 = "domain";
        arg1 = ((api.W2.c) self).f(arg1);
        arg1 = api.e7.t.a(o2, arg1);
        arg1 = api.f7.L.e(arg1);
        arg1 = ((api.x5.y) o0).d(o1, arg1);
        return arg1;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o1 = api.G5.e.n;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i1 = api.G5.f.d(o1, arg1, i2, i3, o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.N8.o.l1(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Character) o0).charValue();
                    i1 = 46;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    arg1 = api.N8.o.i1(arg1, i0);
                case 7:
                    return arg1;
                case 8:
                    return o0;
            }
        }
    }

    /** i(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "collection";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sortedBy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.W2.c$b.$allocate();
        ((api.W2.c$b) o0).$init(arg2);
        arg2 = api.W2.c$d.$allocate();
        ((api.W2.c$d) arg2).$init(o0);
        arg1 = api.f7.q.S0(arg1, arg2);
        return arg1;
    }

    /** j(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "collection";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sortedBy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.W2.c$c.$allocate();
        ((api.W2.c$c) o0).$init(arg2);
        arg2 = api.W2.c$e.$allocate();
        ((api.W2.c$e) arg2).$init(o0);
        arg1 = api.f7.q.S0(arg1, arg2);
        return arg1;
    }
}
