package lowered.h4;

/** RowIteratorImpl.kt (h4.h) */
public final class RowIteratorImpl {
    /** Lh4/h$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement; */
    public Object stmt;
    public boolean closed;
    public boolean stepped;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h4.RowIteratorImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h4.RowIteratorImpl$a) o0).$init(o1);
        api.h4.RowIteratorImpl.k = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.h4.RowIteratorImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.h4.RowIteratorImpl.l = o0;
        return;
    }

    /** <init>(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V */
    public static void initialize(Object self, Object stmt) throws Throwable {
        Object o0 = null;
        o0 = "stmt";
        api.kotlin.jvm.internal.Intrinsics.g(stmt, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h4.RowIteratorImpl) self).stmt = stmt;
        return;
    }

    /** N()Lh4/e; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.RowIteratorImpl) self).V();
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

    /** V()Lh4/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h4.RowIteratorImpl) self).closed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.h4.RowIteratorImpl) self).hasNext();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.h4.RowImpl.$allocate();
                        o2 = ((api.h4.RowIteratorImpl) self).stmt;
                        ((api.h4.RowImpl) o0).$init(o2);
                        i2 = 0;
                        o2 = null;
                        ((api.h4.RowIteratorImpl) self).stepped = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = o0;
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o2 = api.h4.RowIteratorImpl.l;
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Error in next(): ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).b(o3, o0);
                    ((api.h4.RowIteratorImpl) self).close();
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
                    i0 = ((api.h4.RowIteratorImpl) self).closed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.h4.RowIteratorImpl) self).stmt;
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).f();
                    i0 = 1;
                    ((api.h4.RowIteratorImpl) self).closed = i0;
                    o0 = api.h4.RowIteratorImpl.l;
                    o1 = api.h4.RowIteratorImpl$b.e;
                    ((api.C3.Logger) o0).d(o1);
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
                    i0 = ((api.h4.RowIteratorImpl) self).stepped;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.h4.RowIteratorImpl) self).closed;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.h4.RowIteratorImpl) self).stmt;
                    i0 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).g();
                    ((api.h4.RowIteratorImpl) self).stepped = i1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    ((api.h4.RowIteratorImpl) self).close();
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
        o0 = ((api.h4.RowIteratorImpl) self).N();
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
