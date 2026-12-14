package lowered.h4;

/** h4.b */
public final class b {
    /** Lh4/b$b; */
    public static Object m;
    /** LC3/n; */
    public static Object n;
    /** Lh4/c; */
    public Object e;
    /** Ll4/c; */
    public Object i;
    /** Le4/f; */
    public Object j;
    /** Lm3/L; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h4.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h4.b$b) o0).$init(o1);
        api.h4.b.m = o0;
        o0 = api.C3.q.a;
        o1 = api.h4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.h4.b.n = o0;
        return;
    }

    /** <init>(Lh4/c;Ll4/c;Le4/f;Lm3/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.h4.b) self).e = arg1;
        ((api.h4.b) self).i = arg2;
        ((api.h4.b) self).j = arg3;
        ((api.h4.b) self).k = arg4;
        arg1 = api.h4.b$a.$allocate();
        ((api.h4.b$a) arg1).$init(self);
        ((api.e4.f) arg3).a(arg1);
        return;
    }

    /** <init>(Lh4/c;Ll4/c;Le4/f;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dbInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = ((api.h4.c) arg1).a();
        o0 = ((api.l4.e) o0).c();
        o1 = api.java.util.Locale.ROOT;
        o0 = ((api.java.lang.String) o0).toLowerCase(o1);
        o1 = "toLowerCase(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "-database-adapter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        arg4 = ((api.m3.N) arg4).b(o0);
        ((api.h4.b) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** D()LC3/n; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.h4.b.n;
        return o0;
    }

    /** K(Lh4/b;)Le4/f; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.h4.b) arg1).j;
        return arg1;
    }

    /** N(Lh4/b;Lh4/d;Ljava/lang/String;)Lh4/g; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.h4.b) arg1).S0(arg2, arg3);
        return arg1;
    }

    /** R(Lh4/b;Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.h4.b) arg1).l = arg2;
        return;
    }

    /** X(Lh4/b;Lh4/d;)Ljava/lang/Boolean; */
    public static Object X(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.b) arg1).T0(arg2);
        return arg1;
    }

    /** f(Lh4/b;Lh4/d;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.b) arg1).s0(arg2);
        return iA0;
    }

    /** f0(Lh4/b;Li4/a;)Ljava/lang/String; */
    public static Object f0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.b) arg1).U0(arg2);
        return arg1;
    }

    /** i(Lh4/b;Lh4/d;Ljava/lang/String;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.b) arg1).x0(arg2, arg3);
        return iA0;
    }

    /** l0(Lh4/b;Li4/c;)Ljava/lang/String; */
    public static Object l0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.b) arg1).V0(arg2);
        return arg1;
    }

    /** n(Lh4/b;Ljava/lang/String;)Z */
    public static int n(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.b) arg1).E0(arg2);
        return iA0;
    }

    /** p(Lh4/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.h4.b) arg1).Q0();
        return arg1;
    }

    /** v(Lh4/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.h4.b) arg1).l;
        return arg1;
    }

    /** A(Lh4/d;Ljava/lang/String;)Le4/e; */
    public static Object A(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.h4.b$o.$allocate();
        ((api.h4.b$o) o0).$init(self, arg1, arg2);
        arg1 = ((api.h4.b) self).I0(o0);
        return arg1;
    }

    /** C0(Ljava/util/List;)Z */
    public static int C0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "statements";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$c.$allocate();
        ((api.h4.b$c) o1).$init(self, arg1);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** E(Lh4/d;)Z */
    public static int E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$f.$allocate();
        ((api.h4.b$f) o1).$init(self, arg1);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** E0(Ljava/lang/String;)Z */
    public static int E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.b) self).Q0();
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

    /** I0(Lt7/a;)Le4/e; */
    public static Object I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h4.b) self).k;
        o1 = api.h4.b$j.$allocate();
        ((api.h4.b$j) o1).$init(self, arg1);
        arg1 = api.m3.F.a(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.e4.e.class);
        return arg1;
    }

    /** M0(Ljava/lang/String;)Z */
    public static int M0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$i.$allocate();
        ((api.h4.b$i) o1).$init(self, arg1);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** N0(Lk4/a;)Z */
    public static int N0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$r.$allocate();
        ((api.h4.b$r) o1).$init(arg1, self);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** P0(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object; */
    public static Object P0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h4.b) self).k;
        o1 = api.h4.b$k.$allocate();
        ((api.h4.b$k) o1).$init(self, arg1, arg2);
        arg1 = api.m3.F.a(o0, o1);
        return arg1;
    }

    /** Q0()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.b) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.h4.b) self).e;
                    o0 = ((api.h4.c) o0).a();
                    o0 = ((api.l4.e) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.h4.b) self).i;
                    ((api.l4.c) o1).f(o0);
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver.$allocate();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).$init();
                    o1 = ((api.h4.b) self).e;
                    o1 = ((api.h4.c) o1).a();
                    o1 = ((api.l4.e) o1).a();
                    i2 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).f(o1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.h4.b.n;
                    o2 = api.h4.b$l.$allocate();
                    ((api.h4.b$l) o2).$init(o1);
                    ((api.C3.n) o0).e(o2);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 6:
                    ((api.h4.b) self).l = o0;
                    o2 = api.h4.b.n;
                    o3 = api.h4.b$m.$allocate();
                    ((api.h4.b$m) o3).$init(o1);
                    ((api.C3.n) o2).d(o3);
                    return o0;
            }
        }
    }

    /** R0(Ljava/lang/String;)Lh4/g; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.b) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.h4.h.$allocate();
                    ((api.h4.h) o0).$init(arg1);
                    return o0;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** S0(Lh4/d;Ljava/lang/String;)Lh4/g; */
    public static Object S0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.h4.b) self).s0(arg1);
        arg1 = ((api.h4.b) self).R0(arg2);
        return arg1;
    }

    /** T0(Lh4/d;)Ljava/lang/Boolean; */
    public static Object T0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.b) self).Q0();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.h4.d) arg1).b();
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
                    o0 = api.h4.b.n;
                    o2 = api.h4.b$q.$allocate();
                    ((api.h4.b$q) o2).$init(arg1);
                    ((api.C3.n) o0).e(o2);
                case 6:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** U0(Li4/a;)Ljava/lang/String; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.i4.a$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "PRIMARY KEY";
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.i4.a$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "NOT NULL";
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.i4.a$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "AUTOINCREMENT";
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.i4.a$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.i4.a$b.class);
                    arg1 = ((api.i4.a$b) arg1).a();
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V0(Li4/c;)Ljava/lang/String; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.i4.c$a ? 1 : 0);
                    o1 = "INTEGER";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.i4.c$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = "TEXT";
                    block = 5; continue;
                case 4:
                    iA1 = (arg1 instanceof api.i4.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.e7.E.a;
        o1 = api.h4.b$e.$allocate();
        ((api.h4.b$e) o1).$init(self);
        ((api.h4.b) self).P0(o0, o1);
        return;
    }

    /** k0(Lh4/d;)Le4/e; */
    public static Object k0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.h4.b$p.$allocate();
        ((api.h4.b$p) o0).$init(self, arg1);
        arg1 = ((api.h4.b) self).I0(o0);
        return arg1;
    }

    /** m0(Lh4/d;)Z */
    public static int m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$h.$allocate();
        ((api.h4.b$h) o1).$init(self, arg1);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** p0(Lh4/d;)Ljava/lang/String; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.d) arg1).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.i4.b.class);
                    o3 = ((api.i4.b) o3).b();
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
                    o4 = bridge.Runtime.cast(o4, api.i4.a.class);
                    i4 = (o4 instanceof api.i4.a$d ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    ((api.java.util.ArrayList) o5).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.i4.b.class);
                    o1 = ((api.i4.b) o1).c();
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
                    o6 = ((api.h4.d) arg1).a();
                    o12 = api.h4.b$d.$allocate();
                    o0 = self;
                    ((api.h4.b$d) o12).$init(self, i1);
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
                    o2 = api.f7.q.u0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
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
                    o1 = api.f7.q.u0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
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
                    o4 = ((api.h4.d) arg1).b();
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

    /** s0(Lh4/d;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.b) self).T0(arg1);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = ((api.h4.b) self).p0(arg1);
                    iA1 = ((api.h4.b) self).E0(arg1);
                    return iA1;
            }
        }
    }

    /** u0(Lh4/d;Ljava/lang/String;)Z */
    public static int u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.b$g.$allocate();
        ((api.h4.b$g) o1).$init(self, arg1, arg2);
        arg1 = ((api.h4.b) self).P0(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** x0(Lh4/d;Ljava/lang/String;)Z */
    public static int x0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.h4.b) self).s0(arg1);
        iA1 = ((api.h4.b) self).E0(arg2);
        return iA1;
    }

    /** z0(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z */
    public static int z0(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "parameterTypes";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "function";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o8 = api.h4.b$n.$allocate();
        o1 = o8;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        o7 = arg5;
        ((api.h4.b$n) o1).$init(o2, o3, o4, o5, i6, o7);
        arg1 = ((api.h4.b) self).P0(o0, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }
}
