package lowered.x0;

/** x0.a */
public final class a {
    /** Lx0/a$a; */
    public static Object d;
    public static String e;
    /** LC3/n; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = api.x0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x0.a$a) o0).$init(o1);
        api.x0.a.d = o0;
        o0 = "base.db";
        api.x0.a.e = o0;
        o0 = api.C3.q.a;
        o1 = api.x0.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.x0.a.f = o0;
        o6 = "blocked_trackers";
        o7 = "total_requests";
        o1 = "bytes_received";
        o2 = "bytes_sent";
        o3 = "bytes_saved";
        o4 = "blocked_ads";
        o5 = "blocked_threats";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.f7.V.i(o0);
        api.x0.a.g = o0;
        return;
    }

    /** <init>(Ln4/g;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.n4.a) self).$init(arg1);
        return;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.x0.a.f;
        o1 = "Applying adaptation N89: fixing negative values in statistics records";
        ((api.C3.n) o0).info(o1);
        o0 = api.h4.c.$allocate();
        o1 = ((api.n4.a) self).c();
        o1 = ((api.n4.g) o1).d();
        o1 = ((api.l4.c) o1).s();
        o2 = "databases";
        o1 = ((api.l4.e) o1).b(o2);
        o2 = api.x0.a.e;
        o1 = ((api.l4.e) o1).b(o2);
        ((api.h4.c) o0).$init(o1);
        o1 = ((api.n4.a) self).c();
        o0 = ((api.n4.g) o1).a(o0);
        o0 = ((api.x0.a) self).f(o0);
        return o0;
    }

    /** d(Lh4/a;)Lx0/a$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C1.c.c;
                    o1 = ((api.h4.a) arg1).k0(o0);
                    o1 = ((api.e4.e) o1).a();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.x0.a$b$e.a;
                    return arg1;
                case 2:
                    o1 = "SELECT COUNT(*) as count FROM statistics";
                    arg1 = ((api.h4.a) arg1).A(o0, o1);
                    arg1 = ((api.e4.e) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.h4.g.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.x0.a$b$a.a;
                    return arg1;
                case 4:
                    try {
                        o0 = ((api.h4.g) arg1).V();
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o2 = "count";
                        o0 = ((api.h4.e) o0).b(o2);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o2 = api.x0.a$b$d.$allocate();
                        ((api.x0.a$b$d) o2).$init(i0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o2 = api.x0.a$b$b.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    api.r7.a.a(arg1, o1);
                    return o2;
                case 12:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o1 = caughtError;
                    api.r7.a.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e(Lh4/a;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.x0.a.g;
                        o1 = " OR ";
                        o6 = api.x0.a$c.e;
                        i7 = 30;
                        i8 = 0;
                        o8 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        o0 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "SELECT EXISTS(SELECT 1 FROM statistics WHERE ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ") as has_negatives";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = api.C1.c.c;
                        arg1 = ((api.h4.a) arg1).A(o1, o0);
                        arg1 = ((api.e4.e) arg1).a();
                        arg1 = bridge.Runtime.cast(arg1, api.h4.g.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 1:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    try {
                        o1 = ((api.h4.g) arg1).V();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o2 = "has_negatives";
                        o1 = ((api.h4.e) o1).b(o2);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.java.lang.Integer) o1).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    i2 = 1;
                    if (i1 != i2) { block = 10; continue; }
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    block = 14; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    try {
                        api.r7.a.a(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return i0;
                case 13:
                    arg1 = caughtError;
                    block = 17; continue;
                case 14:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o1 = caughtError;
                case 16:
                    try {
                        api.r7.a.a(arg1, o0);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    o0 = api.x0.a.f;
                    o1 = "Error checking for negative values";
                    ((api.C3.n) o0).error(o1, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lh4/a;)Ln4/b; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x0.a) self).d(arg1);
                    i1 = (o0 instanceof api.x0.a$b$d ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o1 = api.x0.a.f;
                    o0 = bridge.Runtime.cast(o0, api.x0.a$b$d.class);
                    i2 = ((api.x0.a$b$d) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Statistics table exists with ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " records";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).info(o2);
                    i0 = ((api.x0.a$b$d) o0).a();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = "Statistics table is empty, no cleanup needed";
                    ((api.C3.n) o1).info(arg1);
                    arg1 = api.n4.b$a.a;
                    return arg1;
                case 3:
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    arg1 = "Statistic table row count is negative. Not proceeding with cleanup";
                    ((api.C3.n) o1).warn(arg1);
                    arg1 = api.n4.b$c.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Statistic table row count is negative: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.n4.b$c) arg1).$init(o0);
                    return arg1;
                case 5:
                    try {
                        iA1 = ((api.x0.a) self).g(i0, arg1);
                        if (iA1 < 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o2 = "Successfully cleaned up ";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(iA1);
                        arg1 = " records with negative values";
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.n) o1).info(arg1);
                        arg1 = api.n4.b$a.a;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = "Cleanup process completed but couldn\'t get number of cleaned records";
                        ((api.C3.n) o1).warn(arg1);
                        arg1 = api.n4.b$c.$allocate();
                        o0 = "Cleanup completed with unknown result";
                        ((api.n4.b$c) arg1).$init(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.x0.a.f;
                    o1 = "Failed to clean up records with negative values";
                    ((api.C3.n) o0).error(o1, arg1);
                    o0 = api.n4.b$c.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception during cleanup: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.n4.b$c) o0).$init(arg1);
                    arg1 = o0;
                case 11:
                    return arg1;
                case 12:
                    arg1 = api.x0.a$b$e.a;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.x0.a.f;
                    o0 = "Statistics table does not exist, no cleanup needed";
                    ((api.C3.n) arg1).info(o0);
                    arg1 = api.n4.b$a.a;
                    return arg1;
                case 14:
                    arg1 = api.x0.a$b$a.a;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.x0.a.f;
                    o0 = "Couldn\'t properly get the row count in statistics table";
                    ((api.C3.n) arg1).warn(o0);
                    arg1 = api.n4.b$c.$allocate();
                    o0 = "Couldn\'t get row count from the table";
                    ((api.n4.b$c) arg1).$init(o0);
                    return arg1;
                case 16:
                    arg1 = api.x0.a$b$c.a;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    arg1 = api.x0.a$b$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.x0.a.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error checking statistics table: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).error(o1);
                    arg1 = api.n4.b$c.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error checking statistics database: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.n4.b$c) arg1).$init(o0);
                    return arg1;
                case 20:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(ILh4/a;)I */
    public static int g(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x0.a) self).e(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.x0.a.f;
                    arg2 = "No records with negative values found, skipping cleanup";
                    ((api.C3.n) oA1).info(arg2);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    o0 = api.x0.a.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting cleanup for records with negative values. Total records: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    o2 = api.x0.a.g;
                    o8 = api.x0.a$d.e;
                    i9 = 30;
                    i10 = 0;
                    o10 = null;
                    o3 = " OR ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    o2 = api.C1.c.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DELETE FROM statistics WHERE ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    i1 = ((api.h4.a) arg2).u0(o2, o1);
                    i2 = -1;
                    if (i1 == 0) { block = 14; continue; }
                case 3:
                    arg2 = ((api.x0.a) self).d(arg2);
                    i1 = (arg2 instanceof api.x0.a$b$d ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.x0.a$b$d.class);
                    iA2 = ((api.x0.a$b$d) arg2).a();
                    i2 = arg1 - iA2;
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = "Successfully removed ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append(i2);
                    o1 = " records with negative values. Remaining records: ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.C3.n) o0).info(oA1);
                    block = 15; continue;
                case 5:
                    oA1 = api.x0.a$b$b.a;
                    arg1 = api.kotlin.jvm.internal.p.b(arg2, oA1);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    oA1 = api.x0.a$b$c.a;
                    arg1 = api.kotlin.jvm.internal.p.b(arg2, oA1);
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    oA1 = api.x0.a$b$e.a;
                    arg1 = api.kotlin.jvm.internal.p.b(arg2, oA1);
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    oA1 = api.x0.a$b$a.a;
                    arg1 = api.kotlin.jvm.internal.p.b(arg2, oA1);
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = "Couldn\'t properly get the row count in statistics table. Reason: ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append$2(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.C3.n) o0).warn(oA1);
                    return i2;
                case 13:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 14:
                    oA1 = "Failed to remove records with negative values, attempting to recover";
                    ((api.C3.n) o0).warn(oA1);
                case 15:
                    return i2;
            }
        }
    }
}
