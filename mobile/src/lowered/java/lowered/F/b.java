package lowered.F;

/** F.b */
public final class b {
    /** LF/b$d; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** LE1/p; */
    public Object a;
    /** Lh/d; */
    public Object b;
    /** LX3/c; */
    public Object c;
    /** Lm3/L; */
    public Object d;
    /** LF/b$c; */
    public Object e;
    /** Lj3/a; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F.b$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F.b$d) o0).$init(o1);
        api.F.b.g = o0;
        o0 = api.C3.q.a;
        o1 = api.F.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.F.b.h = o0;
        return;
    }

    /** <init>(LE1/p;Lh/d;Lm3/e;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.F.b) self).a = arg1;
        ((api.F.b) self).b = arg2;
        ((api.F.b) self).c = arg4;
        arg1 = "permissions-provider";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.F.b) self).d = arg1;
        arg2 = api.F.b$c.$allocate();
        ((api.F.b$c) arg2).$init();
        ((api.F.b) self).e = arg2;
        arg2 = api.j3.a.$allocate();
        o1 = api.j3.b$b.b;
        o4 = api.F.b$k.$allocate();
        ((api.F.b$k) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg2;
        ((api.j3.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.F.b) self).f = arg2;
        arg2 = api.F.b$a.$allocate();
        ((api.F.b$a) arg2).$init(self);
        ((api.m3.P) arg1).d(arg2);
        o5 = api.F.b$b.$allocate();
        ((api.F.b$b) o5).$init(self);
        arg1 = api.u1.d$b.class;
        o1 = api.kotlin.jvm.internal.H.b(arg1);
        i4 = 1;
        o0 = arg3;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.F.b) arg1).j(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** b(LF/b;[LF/b$e;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.F.b) arg1).k(arg2);
        return;
    }

    /** c(LF/b;)Lh/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.F.b) arg1).b;
        return arg1;
    }

    /** d(LF/b;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.F.b) arg1).s();
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.F.b.h;
        return o0;
    }

    /** f(LF/b;)Lj3/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.F.b) arg1).f;
        return arg1;
    }

    /** g(LF/b;Lu1/d$b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.F.b) arg1).u(arg2);
        return;
    }

    /** h([LF/b$e;)Lm3/s; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "exclusions";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.F.b) self).d;
        o1 = api.F.b$h.$allocate();
        ((api.F.b$h) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** i(Ljava/util/List;LF/b$e;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "exclusions";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.F.b) self).d;
        o1 = api.F.b$i.$allocate();
        ((api.F.b$i) o1).$init(self, arg2, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** j(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.m.class);
                    o3 = ((api.z1.m) o3).d();
                    i3 = ((api.java.util.List) o3).contains(o0);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.z1.m.class);
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(o2);
                    if (o0 != null) { block = 1; continue; }
                case 9:
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(o2);
                    block = 1; continue;
                case 10:
                    o1 = ((api.java.util.Map) arg4).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.java.util.Map) arg3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o3 = o1;
                    block = 15; continue;
                case 14:
                    o1 = api.f7.q.e(o0);
                    block = 13; continue;
                case 15:
                    o0 = api.z1.m.$allocate();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 14;
                    i8 = 0;
                    o8 = null;
                    o2 = o0;
                    ((api.z1.m) o2).$init(o3, o4, o5, o6, i7, o8);
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(o0);
                    ((api.java.util.List) arg1).add(o0);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** k([LF/b$e;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.b) self).b;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).w(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o3, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = api.java.lang.Integer.valueOf(i4);
                    o6 = api.e7.t.a(o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o1, o5);
                    block = 1; continue;
                case 6:
                    o1 = api.f7.L.s(o1);
                    o2 = api.F.b$j.$allocate();
                    ((api.F.b$j) o2).$init(arg1, self, o0, o1);
                    ((api.F.b) self).y(o2);
                    return;
            }
        }
    }

    /** l()Ljava/util/List; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = api.a4.a.$allocate();
                    o2 = api.D1.g.k;
                    ((api.a4.a) o1).$init(o2);
                    o2 = ((api.F.b) self).c;
                    o3 = "/preset/permissions/block_ads_exclusions.json";
                    o0 = ((api.x5.b) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.c) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.g.class);
                    o3 = ((api.D1.g) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** m(LF/b$e;Ljava/lang/String;)LD1/g; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "defaultExclusions";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.F.b$g.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.F.b) self).l();
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.F.b) self).n();
                    block = 7; continue;
                case 6:
                    arg1 = ((api.F.b) self).r();
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.D1.g.class);
                    o1 = ((api.D1.g) o1).a();
                    i1 = api.kotlin.jvm.internal.p.b(o1, arg2);
                    if (i1 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.D1.g.class);
                    return o0;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = api.a4.a.$allocate();
                    o2 = api.D1.g.k;
                    ((api.a4.a) o1).$init(o2);
                    o2 = ((api.F.b) self).c;
                    o3 = "/preset/permissions/filter_https_traffic_exclusions.json";
                    o0 = ((api.x5.b) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.c) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.g.class);
                    o3 = ((api.D1.g) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** o()Ljava/util/List; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.b) self).e;
        o0 = ((api.F.b$c) o0).b();
        o0 = ((api.F.b) self).p(o0);
        return o0;
    }

    /** p(LF/b$f;)Ljava/util/List; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    arg1 = ((api.F.b) self).q(arg1);
                    i1 = 1;
                    arg1 = ((api.x5.b) o0).e(arg1, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    return arg1;
            }
        }
    }

    /** q(LF/b$f;)Ljava/lang/String; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F.b$g.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = "/preset/permissions/filter_https_traffic_inclusions.txt";
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = "/preset/permissions/filter_https_traffic_inclusions_problematic_devices.txt";
                case 5:
                    return arg1;
            }
        }
    }

    /** r()Ljava/util/List; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = api.a4.a.$allocate();
                    o2 = api.D1.g.k;
                    ((api.a4.a) o1).$init(o2);
                    o2 = ((api.F.b) self).c;
                    o3 = "/preset/permissions/filter_traffic_exclusions.json";
                    o0 = ((api.x5.b) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.c) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.g.class);
                    o3 = ((api.D1.g) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** s()Ljava/util/List; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.b) self).a;
                    o0 = ((api.E1.p) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** t(Ljava/lang/String;)Z */
    public static int t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.F.b) self).o();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = 1;
                    i1 = api.N8.o.x(o1, arg1, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    return i2;
            }
        }
    }

    /** u(Lu1/d$b;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        arg1 = ((api.F.b) self).f;
        ((api.j3.a) arg1).g();
        return;
    }

    /** v()Ljava/util/Map; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.b) self).d;
        o1 = api.F.b$l.$allocate();
        ((api.F.b$l) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.b) self).d;
        o1 = api.F.b$m.$allocate();
        ((api.F.b$m) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** x(Ljava/util/List;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.b) self).a;
        ((api.E1.p) o0).b(arg1);
        return;
    }

    /** y(Lkotlin/jvm/functions/Function1;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "block";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.F.b) self).s();
                        o0 = api.f7.q.b1(o0);
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                        ((api.F.b) self).x(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
