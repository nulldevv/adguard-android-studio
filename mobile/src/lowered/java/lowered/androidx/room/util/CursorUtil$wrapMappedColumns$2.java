package lowered.androidx.room.util;

/** androidx.room.util.CursorUtil$wrapMappedColumns$2 */
public final class CursorUtil$wrapMappedColumns$2 {
    /** [Ljava/lang/String; */
    public String[] $columnNames;
    /** [I */
    public int[] $mapping;

    /** <init>(Landroid/database/Cursor;[Ljava/lang/String;[I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.room.util.CursorUtil$wrapMappedColumns$2) self).$columnNames = arg2;
        ((api.androidx.room.util.CursorUtil$wrapMappedColumns$2) self).$mapping = arg3;
        ((api.android.database.CursorWrapper) self).$init(arg1);
        return;
    }

    /** getColumnIndex(Ljava/lang/String;)I */
    public static int getColumnIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "columnName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.room.util.CursorUtil$wrapMappedColumns$2) self).$columnNames;
                    o1 = ((api.androidx.room.util.CursorUtil$wrapMappedColumns$2) self).$mapping;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i3];
                    i6 = i4 + 1;
                    i7 = 1;
                    i5 = api.N8.o.x(o5, arg1, i7);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((int[]) o1)[i4];
                    return iA1;
                case 4:
                    i3 = i3 + 1;
                    i4 = i6;
                    block = 1; continue;
                case 5:
                    iA1 = ((api.android.database.CursorWrapper) self).$parent$getColumnIndex(arg1);
                    return iA1;
            }
        }
    }
}
