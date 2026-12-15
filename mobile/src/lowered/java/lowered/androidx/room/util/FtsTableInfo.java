package lowered.androidx.room.util;

/** FtsTableInfo.kt (androidx.room.util.FtsTableInfo) */
public final class FtsTableInfo {
    /** Landroidx/room/util/FtsTableInfo$Companion; */
    public static Object Companion;
    /** [Ljava/lang/String; */
    public static String[] FTS_OPTIONS;
    /** Ljava/util/Set; */
    public Object columns;
    public String name;
    /** Ljava/util/Set; */
    public Object options;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0;
        o0 = api.androidx.room.util.FtsTableInfo$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.util.FtsTableInfo$Companion) o0).$init(o1);
        api.androidx.room.util.FtsTableInfo.Companion = o0;
        o9 = "prefix=";
        o10 = "uncompress=";
        o2 = "tokenize=";
        o3 = "compress=";
        o4 = "content=";
        o5 = "languageid=";
        o6 = "matchinfo=";
        o7 = "notindexed=";
        o8 = "order=";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
        api.androidx.room.util.FtsTableInfo.FTS_OPTIONS = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)V */
    public static void initialize(Object self, Object name, Object columns, Object createSql) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "columns";
        api.kotlin.jvm.internal.Intrinsics.g(columns, o0);
        o0 = "createSql";
        api.kotlin.jvm.internal.Intrinsics.g(createSql, o0);
        o0 = api.androidx.room.util.FtsTableInfo.Companion;
        createSql = ((api.androidx.room.util.FtsTableInfo$Companion) o0).parseOptions(createSql);
        ((api.androidx.room.util.FtsTableInfo) self).$init(name, columns, createSql);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object name, Object columns, Object options) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "columns";
        api.kotlin.jvm.internal.Intrinsics.g(columns, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.util.FtsTableInfo) self).name = name;
        ((api.androidx.room.util.FtsTableInfo) self).columns = columns;
        ((api.androidx.room.util.FtsTableInfo) self).options = options;
        return;
    }

    /** access$getFTS_OPTIONS$cp()[Ljava/lang/String; */
    public static Object access$getFTS_OPTIONS$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.util.FtsTableInfo.FTS_OPTIONS;
        return o0;
    }

    /** parseOptions(Ljava/lang/String;)Ljava/util/Set; */
    public static Object parseOptions(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.util.FtsTableInfo.Companion;
        arg1 = ((api.androidx.room.util.FtsTableInfo$Companion) o0).parseOptions(arg1);
        return arg1;
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/FtsTableInfo; */
    public static Object read(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.util.FtsTableInfo.Companion;
        arg1 = ((api.androidx.room.util.FtsTableInfo$Companion) o0).read(arg1, arg2);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != other) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (other instanceof api.androidx.room.util.FtsTableInfo ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.room.util.FtsTableInfo) self).name;
                    other = bridge.Runtime.cast(other, api.androidx.room.util.FtsTableInfo.class);
                    o2 = ((api.androidx.room.util.FtsTableInfo) other).name;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.androidx.room.util.FtsTableInfo) self).columns;
                    o2 = ((api.androidx.room.util.FtsTableInfo) other).columns;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.androidx.room.util.FtsTableInfo) self).options;
                    other = ((api.androidx.room.util.FtsTableInfo) other).options;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.room.util.FtsTableInfo) self).name;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.room.util.FtsTableInfo) self).columns;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.room.util.FtsTableInfo) self).options;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "FtsTableInfo{name=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.FtsTableInfo) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\', columns=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.FtsTableInfo) self).columns;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", options=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.FtsTableInfo) self).options;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "\'}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
