package lowered.androidx.room.util;

/** androidx.room.util.ViewInfo */
public final class ViewInfo {
    /** Landroidx/room/util/ViewInfo$Companion; */
    public static Object Companion;
    public String name;
    public String sql;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.util.ViewInfo$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.util.ViewInfo$Companion) o0).$init(o1);
        api.androidx.room.util.ViewInfo.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.util.ViewInfo) self).name = arg1;
        ((api.androidx.room.util.ViewInfo) self).sql = arg2;
        return;
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/ViewInfo; */
    public static Object read(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.util.ViewInfo.Companion;
        arg1 = ((api.androidx.room.util.ViewInfo$Companion) o0).read(arg1, arg2);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.room.util.ViewInfo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.androidx.room.util.ViewInfo) self).name;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.room.util.ViewInfo.class);
                    o3 = ((api.androidx.room.util.ViewInfo) arg1).name;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 5:
                    o1 = ((api.androidx.room.util.ViewInfo) self).sql;
                    arg1 = ((api.androidx.room.util.ViewInfo) arg1).sql;
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i2;
                case 11:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.util.ViewInfo) self).name;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.room.util.ViewInfo) self).sql;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ViewInfo{name=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.ViewInfo) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\', sql=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.ViewInfo) self).sql;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\'}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
