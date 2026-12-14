package lowered.R3;

/** R3.c */
public final class c {
    /** LR3/c$a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;
    /** Lz7/h; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.R3.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R3.c$a) o0).$init(o1);
        api.R3.c.a = o0;
        o0 = api.C3.q.a;
        o1 = api.R3.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.R3.c.b = o0;
        o0 = api.z7.h.$allocate();
        i1 = 400;
        i2 = 599;
        ((api.z7.h) o0).$init(i1, i2);
        api.R3.c.c = o0;
        return;
    }

    /** <init>(LQ3/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.Q3.b) arg1).a();
                    arg1 = ((api.Q3.b) arg1).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = api.P3.r.a;
                    ((api.P3.r$a) o1).c(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** a(LQ3/f;)LQ3/l; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Q3.f) arg1).c();
                    o1 = api.R3.c$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.R3.c) self).g(arg1);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.R3.c) self).e(arg1);
                case 5:
                    return arg1;
            }
        }
    }

    /** b(LQ3/g;)[B */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Q3.g$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Q3.g$e.class);
                    arg1 = ((api.Q3.g$e) arg1).a();
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.Q3.g$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Q3.g$c.class);
                    arg1 = ((api.Q3.g$c) arg1).a();
                    arg1 = api.N8.o.u(arg1);
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.Q3.g$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.x5.y.a;
                    arg1 = bridge.Runtime.cast(arg1, api.Q3.g$b.class);
                    arg1 = ((api.Q3.g$b) arg1).a();
                    o1 = api.K5.b.$allocate();
                    ((api.K5.b) o1).$init();
                    arg1 = ((api.x5.y) o0).b(arg1, o1);
                    arg1 = ((api.K5.c) arg1).$toString();
                    arg1 = api.N8.o.u(arg1);
                    block = 8; continue;
                case 6:
                    o0 = api.Q3.g$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return arg1;
                case 9:
                    iA1 = (arg1 instanceof api.Q3.g$d ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Handled by a dedicated path";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LP3/r;LQ3/f;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.f) arg2).f();
                    ((api.P3.r) arg1).c(o0);
                    o0 = ((api.Q3.f) arg2).b();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.P3.r) arg1).d(o2, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.Q3.f) arg2).d();
                    o0 = ((api.Q3.k) o0).g();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.P3.r) arg1).f(i0);
                case 5:
                    o0 = ((api.Q3.f) arg2).d();
                    o0 = ((api.Q3.k) o0).d();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.P3.r) arg1).e(i0);
                case 7:
                    o0 = ((api.Q3.f) arg2).d();
                    o0 = ((api.Q3.k) o0).f();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.P3.r) arg1).a(o0);
                case 9:
                    arg2 = ((api.Q3.f) arg2).d();
                    iA2 = ((api.Q3.k) arg2).e();
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    iA2 = 1;
                    ((api.P3.r) arg1).b(iA2);
                case 11:
                    return;
            }
        }
    }

    /** d(LQ3/f;LQ3/g;)LQ3/l; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.f) arg1).d();
                    o0 = ((api.R3.c) self).i(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.R3.c.b;
                    o1 = api.x5.y.a;
                    o2 = ((api.Q3.f) arg1).f();
                    o1 = ((api.x5.y) o1).i(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The historical POST path has no response size limit, ignoring it for \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(o1);
                case 2:
                    o0 = api.P3.q.$allocate();
                    ((api.P3.q) o0).$init();
                    ((api.R3.c) self).c(o0, arg1);
                    i1 = (arg2 instanceof api.Q3.g$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.Q3.g$b.class);
                    arg2 = ((api.Q3.g$b) arg2).a();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.P3.u) o0).M(o2, o1);
                    block = 4; continue;
                case 6:
                    i1 = (arg2 instanceof api.Q3.g$c ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.Q3.g$c.class);
                    o1 = ((api.Q3.g$c) arg2).a();
                    o1 = ((api.P3.u) o0).P(o1);
                    o1 = bridge.Runtime.cast(o1, api.P3.q.class);
                    o2 = "Content-Type";
                    arg2 = ((api.Q3.g$c) arg2).getContentType();
                    ((api.P3.a) o1).g(o2, arg2);
                    block = 13; continue;
                case 8:
                    o1 = api.Q3.g$a.a;
                    i1 = api.kotlin.jvm.internal.p.b(arg2, o1);
                    if (i1 != 0) { block = 13; continue; }
                case 9:
                    i1 = (arg2 instanceof api.Q3.g$d ? 1 : 0);
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    iA2 = (arg2 instanceof api.Q3.g$e ? 1 : 0);
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Handled by a dedicated path";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg2 = ((api.P3.a) o0).x();
                    o0 = ((api.P3.v) arg2).b();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = api.N8.o.u(o0);
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                case 16:
                    arg1 = ((api.R3.c) self).k(arg2, arg1, o0);
                    return arg1;
            }
        }
    }

    /** e(LQ3/f;)LQ3/l; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.f) arg1).e();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.P3.m.$allocate();
                    o3 = api.R3.c$b.$allocate();
                    ((api.R3.c$b) o3).$init(o0);
                    ((api.P3.m) o2).$init(o3);
                    ((api.R3.c) self).c(o2, arg1);
                    o0 = ((api.Q3.f) arg1).d();
                    o0 = ((api.R3.c) self).i(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    l3 = ((api.java.lang.Number) o0).longValue();
                    ((api.P3.g) o2).J(l3);
                case 3:
                    o0 = ((api.P3.a) o2).x();
                    arg1 = ((api.R3.c) self).k(o0, arg1, o1);
                    return arg1;
                case 4:
                    o0 = api.P3.p.$allocate();
                    ((api.P3.p) o0).$init();
                    ((api.R3.c) self).c(o0, arg1);
                    o2 = ((api.Q3.f) arg1).d();
                    o2 = ((api.R3.c) self).i(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    l2 = ((api.java.lang.Number) o2).longValue();
                    ((api.P3.k) o0).J(l2);
                case 6:
                    o0 = ((api.P3.a) o0).x();
                    o2 = ((api.P3.v) o0).b();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o1 = api.N8.o.u(o2);
                case 8:
                    arg1 = ((api.R3.c) self).k(o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** f(LQ3/f;LQ3/g$d;)LQ3/l; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.g$d) arg2).b();
                    o0 = api.f7.q.O0(o0);
                    o0 = bridge.Runtime.cast(o0, api.Q3.e.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg2 = "The historical Android HTTP stack sends exactly one file per multipart request";
                    arg1 = ((api.R3.c) self).m(arg1, arg2);
                    return arg1;
                case 2:
                    o1 = api.P3.q.$allocate();
                    ((api.P3.q) o1).$init();
                    ((api.R3.c) self).c(o1, arg1);
                    arg2 = ((api.Q3.g$d) arg2).a();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.P3.u) o1).M(o3, o2);
                    block = 3; continue;
                case 5:
                    arg2 = ((api.Q3.e) o0).b();
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.Q3.e) o0).c();
                    ((api.java.io.File) o2).$init(o3);
                    o0 = ((api.Q3.e) o0).a();
                    ((api.P3.u) o1).K(arg2, o2, o0);
                    arg2 = ((api.P3.a) o1).x();
                    o0 = ((api.P3.v) arg2).b();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = api.N8.o.u(o0);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    arg1 = ((api.R3.c) self).k(arg2, arg1, o0);
                    return arg1;
            }
        }
    }

    /** g(LQ3/f;)LQ3/l; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.f) arg1).a();
                    o1 = ((api.Q3.f) arg1).e();
                    i2 = (o0 instanceof api.Q3.g$d ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = "A multipart POST cannot stream its response through the historical Android HTTP stack";
                    arg1 = ((api.R3.c) self).m(arg1, o0);
                    block = 10; continue;
                case 3:
                    i3 = (o0 instanceof api.Q3.g$e ? 1 : 0);
                    if (i3 != 0) { block = 9; continue; }
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.Q3.g$d.class);
                    arg1 = ((api.R3.c) self).f(arg1, o0);
                    block = 10; continue;
                case 8:
                    arg1 = ((api.R3.c) self).d(arg1, o0);
                    block = 10; continue;
                case 9:
                    arg1 = ((api.R3.c) self).h(arg1, o1);
                case 10:
                    return arg1;
            }
        }
    }

    /** h(LQ3/f;LQ3/n;)LQ3/l; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    block = 7; continue;
                case 5:
                    o2 = api.R3.c$b.$allocate();
                    if (arg2 == null) { block = 24; continue; }
                case 6:
                    ((api.R3.c$b) o2).$init(arg2);
                case 7:
                    arg2 = api.P3.o.$allocate();
                    ((api.P3.o) arg2).$init(o2);
                    ((api.R3.c) self).c(arg2, arg1);
                    o2 = ((api.Q3.f) arg1).d();
                    o2 = ((api.R3.c) self).i(o2);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    l2 = ((api.java.lang.Number) o2).longValue();
                    ((api.P3.i) arg2).K(l2);
                case 9:
                    o2 = ((api.Q3.f) arg1).a();
                    o3 = ((api.Q3.g) o2).getContentType();
                    if (o3 == null) { block = 15; continue; }
                case 10:
                    o4 = "Content-Type";
                    i5 = ((api.R3.c) self).j(arg1, o4);
                    i5 = i5 ^ 1;
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o3 = o0;
                case 13:
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    ((api.P3.a) arg2).g(o4, o3);
                case 15:
                    o2 = ((api.R3.c) self).b(o2);
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    ((api.P3.i) arg2).J(o2);
                case 17:
                    arg2 = ((api.P3.a) arg2).x();
                    if (o1 == null) { block = 23; continue; }
                case 18:
                    o2 = ((api.P3.v) arg2).a();
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o1 = o0;
                case 21:
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o0 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                case 23:
                    arg1 = ((api.R3.c) self).k(arg2, arg1, o0);
                    return arg1;
                case 24:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Required value was null.";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(LQ3/k;)Ljava/lang/Long; */
    public static Object i(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Q3.k) arg1).h();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** j(LQ3/f;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.Q3.f) arg1).b();
                    arg1 = ((api.java.util.Map) arg1).keySet();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i2 = 1;
                    i0 = api.N8.o.x(o0, arg2, i2);
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    return i1;
            }
        }
    }

    /** k(LP3/v;LQ3/f;[B)LQ3/l; */
    public static Object k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P3.v) arg1).c();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i5 = i1;
                    block = 3; continue;
                case 2:
                    i1 = ((api.P3.v) arg1).c();
                    block = 1; continue;
                case 3:
                    o0 = ((api.P3.v) arg1).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.R3.c) self).l(o0, arg2, i5);
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = o1;
                case 6:
                    arg1 = ((api.P3.v) arg1).d();
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.Q3.f) arg2).f();
                case 8:
                    o4 = arg1;
                    if (arg3 == null) { block = 12; continue; }
                case 9:
                    if (o7 == null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.Q3.f) arg2).d();
                    iA1 = ((api.Q3.k) arg1).e();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o6 = o1;
                    block = 14; continue;
                case 13:
                    o6 = arg3;
                case 14:
                    arg1 = api.Q3.l.$allocate();
                    o2 = arg1;
                    o3 = arg2;
                    ((api.Q3.l) o2).$init(o3, o4, i5, o6, o7);
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/Exception;LQ3/f;I)Ljava/lang/Exception; */
    public static Object l(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P3.s ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.Q3.r.$allocate();
                    oA3 = ((api.Q3.f) arg2).d();
                    l0 = ((api.Q3.k) oA3).h();
                    arg2 = ((api.Q3.f) arg2).f();
                    ((api.Q3.r) arg1).$init(l0, arg2);
                    block = 7; continue;
                case 2:
                    arg2 = ((api.Q3.f) arg2).d();
                    iA2 = ((api.Q3.k) arg2).e();
                    if (iA2 == 0) { block = 7; continue; }
                case 3:
                    arg2 = api.R3.c.c;
                    i0 = ((api.z7.f) arg2).b();
                    iA2 = ((api.z7.f) arg2).c();
                    if (arg3 > iA2) { block = 7; continue; }
                case 4:
                    if (i0 > arg3) { block = 7; continue; }
                case 5:
                    iA2 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.Q3.o.$allocate();
                    ((api.Q3.o) arg1).$init(arg3);
                case 7:
                    return arg1;
            }
        }
    }

    /** m(LQ3/f;Ljava/lang/String;)LQ3/l; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.R3.c.b;
        o1 = api.x5.y.a;
        o2 = ((api.Q3.f) arg1).f();
        o1 = ((api.x5.y) o1).i(o2);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Cannot perform the request to \'";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = "\': ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append(arg2);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.n) o0).warn(o1);
        o0 = api.Q3.l.f;
        arg1 = ((api.Q3.l$a) o0).b(arg1, arg2);
        return arg1;
    }
}
