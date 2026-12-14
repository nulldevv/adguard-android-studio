package lowered.k3;

/** k3.h */
public final class h {
    /** Lk3/h$a; */
    public static Object k;
    /** LF2/n; */
    public static Object l;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement; */
    public Object e;
    public boolean i;
    public boolean j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k3.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k3.h$a) o0).$init(o1);
        api.k3.h.k = o0;
        o0 = api.F2.q.a;
        o1 = api.k3.h.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.k3.h.l = o0;
        return;
    }

    /** <init>(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "stmt";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k3.h) self).e = arg1;
        return;
    }

    /** N()Lk3/e; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.h) self).X();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** X()Lk3/e; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k3.h) self).i;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.k3.h) self).hasNext();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.k3.f.$allocate();
                        o2 = ((api.k3.h) self).e;
                        ((api.k3.f) o0).$init(o2);
                        i2 = 0;
                        o2 = null;
                        ((api.k3.h) self).j = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = o0;
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o2 = api.k3.h.l;
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Error in next(): ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o2).c(o3, o0);
                    ((api.k3.h) self).close();
                case 7:
                    return o1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k3.h) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.k3.h) self).e;
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).f();
                    i0 = 1;
                    ((api.k3.h) self).i = i0;
                    o0 = api.k3.h.l;
                    o1 = api.k3.h$b.e;
                    ((api.F2.n) o0).e(o1);
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k3.h) self).j;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.k3.h) self).i;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.k3.h) self).e;
                    i0 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).g();
                    ((api.k3.h) self).j = i1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    ((api.k3.h) self).close();
                    return i2;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        return self;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k3.h) self).N();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
