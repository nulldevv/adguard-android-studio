package lowered.androidx.sqlite.db;

/** androidx.sqlite.db.SimpleSQLiteQuery$Companion */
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
    public static void bind(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(arg2);
                    block = 23; continue;
                case 2:
                    i0 = (arg3 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, byte[].class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindBlob(arg2, arg3);
                    block = 23; continue;
                case 4:
                    i0 = (arg3 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) arg3).floatValue());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA3));
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindDouble(arg2, Double.longBitsToDouble(l0));
                    block = 23; continue;
                case 6:
                    i0 = (arg3 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg3).doubleValue());
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindDouble(arg2, Double.longBitsToDouble(l0));
                    block = 23; continue;
                case 8:
                    i0 = (arg3 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg3).longValue();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(arg2, l0);
                    block = 23; continue;
                case 10:
                    i0 = (arg3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg3).intValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(arg2, l0);
                    block = 23; continue;
                case 12:
                    i0 = (arg3 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg3).shortValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(arg2, l0);
                    block = 23; continue;
                case 14:
                    i0 = (arg3 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) arg3).byteValue();
                    l0 = (long) iA3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(arg2, l0);
                    block = 23; continue;
                case 16:
                    i0 = (arg3 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(arg2, arg3);
                    block = 23; continue;
                case 18:
                    i0 = (arg3 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 19:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    if (iA3 == 0) { block = 21; continue; }
                case 20:
                    l0 = 1L;
                    block = 22; continue;
                case 21:
                    l0 = 0L;
                case 22:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(arg2, l0);
                case 23:
                    return;
                case 24:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot bind ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg3);
                    arg3 = " at index ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteProgram;[Ljava/lang/Object;)V */
    public static void bind$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statement";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg2)[i1];
                    i1 = i1 + 1;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) self).bind(arg1, i1, o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
