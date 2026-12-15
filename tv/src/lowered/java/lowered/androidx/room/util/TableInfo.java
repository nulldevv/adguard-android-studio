package lowered.androidx.room.util;

/** TableInfo.kt (androidx.room.util.TableInfo) */
public final class TableInfo {
    public static final int CREATED_FROM_DATABASE = 2;
    public static final int CREATED_FROM_ENTITY = 1;
    public static int CREATED_FROM_UNKNOWN;
    /** Landroidx/room/util/TableInfo$Companion; */
    public static Object Companion;
    /** Ljava/util/Map; */
    public Object columns;
    /** Ljava/util/Set; */
    public Object foreignKeys;
    /** Ljava/util/Set; */
    public Object indices;
    public String name;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.util.TableInfo$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.util.TableInfo$Companion) o0).$init(o1);
        api.androidx.room.util.TableInfo.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;)V */
    public static void initialize(Object self, Object name, Object columns, Object foreignKeys) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "columns";
        api.kotlin.jvm.internal.Intrinsics.f(columns, o0);
        o0 = "foreignKeys";
        api.kotlin.jvm.internal.Intrinsics.f(foreignKeys, o0);
        o0 = api.n6.V.d();
        ((api.androidx.room.util.TableInfo) self).$init(name, columns, foreignKeys, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object name, Object columns, Object foreignKeys, Object indices) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "columns";
        api.kotlin.jvm.internal.Intrinsics.f(columns, o0);
        o0 = "foreignKeys";
        api.kotlin.jvm.internal.Intrinsics.f(foreignKeys, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.util.TableInfo) self).name = name;
        ((api.androidx.room.util.TableInfo) self).columns = columns;
        ((api.androidx.room.util.TableInfo) self).foreignKeys = foreignKeys;
        ((api.androidx.room.util.TableInfo) self).indices = indices;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg4 = null;
                case 2:
                    ((api.androidx.room.util.TableInfo) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/TableInfo; */
    public static Object read(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.util.TableInfo.Companion;
        arg1 = ((api.androidx.room.util.TableInfo$Companion) o0).read(arg1, arg2);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.room.util.TableInfo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.androidx.room.util.TableInfo) self).name;
                    other = bridge.Runtime.cast(other, api.androidx.room.util.TableInfo.class);
                    o3 = ((api.androidx.room.util.TableInfo) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.room.util.TableInfo) self).columns;
                    o3 = ((api.androidx.room.util.TableInfo) other).columns;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.androidx.room.util.TableInfo) self).foreignKeys;
                    o3 = ((api.androidx.room.util.TableInfo) other).foreignKeys;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.androidx.room.util.TableInfo) self).indices;
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    other = ((api.androidx.room.util.TableInfo) other).indices;
                    if (other != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                case 14:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.room.util.TableInfo) self).name;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.room.util.TableInfo) self).columns;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.room.util.TableInfo) self).foreignKeys;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "TableInfo{name=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\', columns=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo) self).columns;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", foreignKeys=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo) self).foreignKeys;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", indices=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo) self).indices;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
