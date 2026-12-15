package lowered.androidx.sqlite.db;

/** SimpleSQLiteQuery.kt (androidx.sqlite.db.SimpleSQLiteQuery$Companion) */
public final class SimpleSQLiteQuery$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) self).$init();
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteProgram;ILjava/lang/Object;)V */
    public static void bind(Object self, Object statement, int arg2, Object arg) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindNull(arg2);
                    block = 23; continue;
                case 2:
                    i0 = (arg instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg = bridge.Runtime.cast(arg, byte[].class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindBlob(arg2, arg);
                    block = 23; continue;
                case 4:
                    i0 = (arg instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) arg).floatValue());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA3));
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindDouble(arg2, Double.longBitsToDouble(l0));
                    block = 23; continue;
                case 6:
                    i0 = (arg instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg).doubleValue());
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindDouble(arg2, Double.longBitsToDouble(l0));
                    block = 23; continue;
                case 8:
                    i0 = (arg instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg).longValue();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(arg2, l0);
                    block = 23; continue;
                case 10:
                    i0 = (arg instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg).intValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(arg2, l0);
                    block = 23; continue;
                case 12:
                    i0 = (arg instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg).shortValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(arg2, l0);
                    block = 23; continue;
                case 14:
                    i0 = (arg instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg).byteValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(arg2, l0);
                    block = 23; continue;
                case 16:
                    i0 = (arg instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg = bridge.Runtime.cast(arg, api.java.lang.String.class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindString(arg2, arg);
                    block = 23; continue;
                case 18:
                    i0 = (arg instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 19:
                    arg = bridge.Runtime.cast(arg, api.java.lang.Boolean.class);
                    iA3 = ((api.java.lang.Boolean) arg).booleanValue();
                    if (iA3 == 0) { block = 21; continue; }
                case 20:
                    l0 = 1L;
                    block = 22; continue;
                case 21:
                    l0 = 0L;
                case 22:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(arg2, l0);
                case 23:
                    return;
                case 24:
                    statement = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot bind ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg);
                    arg = " at index ";
                    ((api.java.lang.StringBuilder) o0).append(arg);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) statement).$init(oA2);
                    throw (Throwable) statement;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteProgram;[Ljava/lang/Object;)V */
    public static void bind2(Object self, Object statement, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statement";
                    api.kotlin.jvm.internal.Intrinsics.g(statement, o0);
                    if (bindArgs != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(bindArgs);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) bindArgs)[i1];
                    i1 = i1 + 1;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) self).bind(statement, i1, o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
