package lowered.k3;

/** k3.b */
public final class b {
    /** Lk3/b$b; */
    public static Object m;
    /** LF2/n; */
    public static Object n;
    /** Lk3/c; */
    public Object e;
    /** Lo3/a; */
    public Object i;
    /** Lh3/f; */
    public Object j;
    /** Lp2/K; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k3.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k3.b$b) o0).$init(o1);
        api.k3.b.m = o0;
        o0 = api.F2.q.a;
        o1 = api.k3.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.k3.b.n = o0;
        return;
    }

    /** <init>(Lk3/c;Lo3/a;Lh3/f;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.k3.b) self).e = arg1;
        ((api.k3.b) self).i = arg2;
        ((api.k3.b) self).j = arg3;
        ((api.k3.b) self).k = arg4;
        arg1 = api.k3.b$a.$allocate();
        ((api.k3.b$a) arg1).$init(self);
        ((api.h3.f) arg3).a(arg1);
        return;
    }

    /** <init>(Lk3/c;Lo3/a;Lh3/f;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dbInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = ((api.k3.c) arg1).a();
        o0 = ((api.o3.c) o0).c();
        o1 = api.java.util.Locale.ROOT;
        o0 = ((api.java.lang.String) o0).toLowerCase(o1);
        o1 = "toLowerCase(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "-database-adapter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        arg4 = ((api.p2.M) arg4).b(o0);
        ((api.k3.b) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** B()LF2/n; */
    public static Object B() throws Throwable {
        Object o0 = null;
        o0 = api.k3.b.n;
        return o0;
    }

    /** J(Lk3/b;)Lh3/f; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.k3.b) arg1).j;
        return arg1;
    }

    /** N(Lk3/b;Lk3/d;Ljava/lang/String;)Lk3/g; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.k3.b) arg1).N0(arg2, arg3);
        return arg1;
    }

    /** S(Lk3/b;Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.k3.b) arg1).l = arg2;
        return;
    }

    /** T(Lk3/b;Lk3/d;)Ljava/lang/Boolean; */
    public static Object T(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.b) arg1).O0(arg2);
        return arg1;
    }

    /** W(Lk3/b;Ll3/a;)Ljava/lang/String; */
    public static Object W(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.b) arg1).P0(arg2);
        return arg1;
    }

    /** f(Lk3/b;Lk3/d;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.b) arg1).s0(arg2);
        return iA0;
    }

    /** g0(Lk3/b;Ll3/c;)Ljava/lang/String; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.b) arg1).Q0(arg2);
        return arg1;
    }

    /** i(Lk3/b;Lk3/d;Ljava/lang/String;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.b) arg1).v0(arg2, arg3);
        return iA0;
    }

    /** m(Lk3/b;Ljava/lang/String;)Z */
    public static int m(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.b) arg1).A0(arg2);
        return iA0;
    }

    /** o(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.k3.b) arg1).L0();
        return arg1;
    }

    /** u(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.k3.b) arg1).l;
        return arg1;
    }

    /** A0(Ljava/lang/String;)Z */
    public static int A0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.b) self).L0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).d(arg1);
                    return iA1;
            }
        }
    }

    /** D0(LB6/a;)Lh3/e; */
    public static Object D0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k3.b) self).k;
        o1 = api.k3.b$j.$allocate();
        ((api.k3.b$j) o1).$init(self, arg1);
        arg1 = api.p2.E.a(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.h3.e.class);
        return arg1;
    }

    /** F0(Ljava/lang/String;)Z */
    public static int F0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$i.$allocate();
        ((api.k3.b$i) o1).$init(self, arg1);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** G0(Lk3/d;)Z */
    public static int G0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$h.$allocate();
        ((api.k3.b$h) o1).$init(self, arg1);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** H0(Ljava/lang/Object;LB6/a;)Ljava/lang/Object; */
    public static Object H0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k3.b) self).k;
        o1 = api.k3.b$k.$allocate();
        ((api.k3.b$k) o1).$init(self, arg1, arg2);
        arg1 = api.p2.E.a(o0, o1);
        return arg1;
    }

    /** K0(Lk3/d;Ljava/lang/String;)Z */
    public static int K0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$g.$allocate();
        ((api.k3.b$g) o1).$init(self, arg1, arg2);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** L0()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.b) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.k3.b) self).e;
                    o0 = ((api.k3.c) o0).a();
                    o0 = ((api.o3.c) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.k3.b) self).i;
                    ((api.o3.a) o1).n(o0);
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver.$allocate();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).$init();
                    o1 = ((api.k3.b) self).e;
                    o1 = ((api.k3.c) o1).a();
                    o1 = ((api.o3.c) o1).a();
                    i2 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).f(o1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.k3.b.n;
                    o2 = api.k3.b$l.$allocate();
                    ((api.k3.b$l) o2).$init(o1);
                    ((api.F2.n) o0).b(o2);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 6:
                    ((api.k3.b) self).l = o0;
                    o2 = api.k3.b.n;
                    o3 = api.k3.b$m.$allocate();
                    ((api.k3.b$m) o3).$init(o1);
                    ((api.F2.n) o2).e(o3);
                    return o0;
            }
        }
    }

    /** M0(Ljava/lang/String;)Lk3/g; */
    public static Object M0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.b) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.k3.h.$allocate();
                    ((api.k3.h) o0).$init(arg1);
                    return o0;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** N0(Lk3/d;Ljava/lang/String;)Lk3/g; */
    public static Object N0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k3.b) self).s0(arg1);
        arg1 = ((api.k3.b) self).M0(arg2);
        return arg1;
    }

    /** O0(Lk3/d;)Ljava/lang/Boolean; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.b) self).L0();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.k3.d) arg1).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "SELECT name FROM sqlite_master WHERE type=\'table\' AND name=\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o0 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(o2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).g();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).f();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.k3.b.n;
                    o2 = api.k3.b$q.$allocate();
                    ((api.k3.b$q) o2).$init(arg1);
                    ((api.F2.n) o0).b(o2);
                case 6:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** P0(Ll3/a;)Ljava/lang/String; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l3.a$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "PRIMARY KEY";
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.l3.a$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "NOT NULL";
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.l3.a$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "AUTOINCREMENT";
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.l3.a$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.l3.a$b.class);
                    arg1 = ((api.l3.a$b) arg1).a();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DEFAULT \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q0(Ll3/c;)Ljava/lang/String; */
    public static Object Q0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l3.c$a ? 1 : 0);
                    o1 = "INTEGER";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.l3.c$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = "TEXT";
                    block = 5; continue;
                case 4:
                    iA1 = (arg1 instanceof api.l3.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** R(Lk3/d;Ljava/lang/String;)Lh3/e; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.k3.b$o.$allocate();
        ((api.k3.b$o) o0).$init(self, arg1, arg2);
        arg1 = ((api.k3.b) self).D0(o0);
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m6.E.a;
        o1 = api.k3.b$e.$allocate();
        ((api.k3.b$e) o1).$init(self);
        ((api.k3.b) self).H0(o0, o1);
        return;
    }

    /** f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z */
    public static int f0(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "parameterTypes";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "function";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o8 = api.k3.b$n.$allocate();
        o1 = o8;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        o7 = arg5;
        ((api.k3.b$n) o1).$init(o2, o3, o4, o5, i6, o7);
        arg1 = ((api.k3.b) self).H0(o0, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** l0(Ln3/a;)Z */
    public static int l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$r.$allocate();
        ((api.k3.b$r) o1).$init(arg1, self);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** o0(Lk3/d;)Ljava/lang/String; */
    public static Object o0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.d) arg1).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.l3.b.class);
                    o3 = ((api.l3.b) o3).b();
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 1; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.l3.a.class);
                    i4 = (o4 instanceof api.l3.a$d ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(o1, i0);
                    ((api.java.util.ArrayList) o5).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l3.b.class);
                    o1 = ((api.l3.b) o1).c();
                    ((api.java.util.Collection) o5).add(o1);
                    block = 10; continue;
                case 12:
                    i0 = ((api.java.util.List) o5).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = 0;
                    o1 = null;
                case 15:
                    o6 = ((api.k3.d) arg1).a();
                    o12 = api.k3.b$d.$allocate();
                    o0 = self;
                    ((api.k3.b$d) o12).$init(self, i1);
                    i13 = 30;
                    i14 = 0;
                    o14 = null;
                    o7 = ", ";
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o2 = api.n6.q.v0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
                    o3 = ")";
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    i12 = 62;
                    i13 = 0;
                    o13 = null;
                    o6 = ", ";
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = api.n6.q.v0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ", PRIMARY KEY (";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 18; continue;
                case 17:
                    o1 = "";
                case 18:
                    o4 = ((api.k3.d) arg1).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "CREATE TABLE IF NOT EXISTS ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " (";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    return o1;
            }
        }
    }

    /** r0(Lk3/d;)Z */
    public static int r0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$f.$allocate();
        ((api.k3.b$f) o1).$init(self, arg1);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** s0(Lk3/d;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.b) self).O0(arg1);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = ((api.k3.b) self).o0(arg1);
                    iA1 = ((api.k3.b) self).A0(arg1);
                    return iA1;
            }
        }
    }

    /** t(Lk3/d;)Lh3/e; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.k3.b$p.$allocate();
        ((api.k3.b$p) o0).$init(self, arg1);
        arg1 = ((api.k3.b) self).D0(o0);
        return arg1;
    }

    /** v0(Lk3/d;Ljava/lang/String;)Z */
    public static int v0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.k3.b) self).s0(arg1);
        iA1 = ((api.k3.b) self).A0(arg2);
        return iA1;
    }

    /** y0(Ljava/util/List;)Z */
    public static int y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "statements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.b$c.$allocate();
        ((api.k3.b$c) o1).$init(self, arg1);
        arg1 = ((api.k3.b) self).H0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }
}
