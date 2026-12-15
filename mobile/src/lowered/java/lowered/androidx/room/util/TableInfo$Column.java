package lowered.androidx.room.util;

/** TableInfo.kt (androidx.room.util.TableInfo$Column) */
public final class TableInfo$Column {
    /** Landroidx/room/util/TableInfo$Column$Companion; */
    public static Object Companion;
    public int affinity;
    public int createdFrom;
    public String defaultValue;
    public String name;
    public boolean notNull;
    public int primaryKeyPosition;
    public String type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.util.TableInfo$Column$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.util.TableInfo$Column$Companion) o0).$init(o1);
        api.androidx.room.util.TableInfo$Column.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;ZI)V */
    public static void initialize(Object self, Object name, Object type, int notNull, int primaryKeyPosition) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = name;
        o3 = type;
        i4 = notNull;
        i5 = primaryKeyPosition;
        ((api.androidx.room.util.TableInfo$Column) o1).$init(o2, o3, i4, i5, o6, i7);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V */
    public static void initialize$2(Object self, Object name, Object type, int notNull, int primaryKeyPosition, Object defaultValue, int createdFrom) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.util.TableInfo$Column) self).name = name;
        ((api.androidx.room.util.TableInfo$Column) self).type = type;
        ((api.androidx.room.util.TableInfo$Column) self).notNull = notNull;
        ((api.androidx.room.util.TableInfo$Column) self).primaryKeyPosition = primaryKeyPosition;
        ((api.androidx.room.util.TableInfo$Column) self).defaultValue = defaultValue;
        ((api.androidx.room.util.TableInfo$Column) self).createdFrom = createdFrom;
        iA1 = ((api.androidx.room.util.TableInfo$Column) self).findAffinity(type);
        ((api.androidx.room.util.TableInfo$Column) self).affinity = iA1;
        return;
    }

    /** defaultValueEquals(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int defaultValueEquals(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.room.util.TableInfo$Column.Companion;
        iA0 = ((api.androidx.room.util.TableInfo$Column$Companion) o0).defaultValueEquals(arg1, arg2);
        return iA0;
    }

    /** findAffinity(Ljava/lang/String;)I */
    public static int findAffinity(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    if (type != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.java.util.Locale.US;
                    o2 = "US";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    type = ((api.java.lang.String) type).toUpperCase(o1);
                    o1 = "this as java.lang.String).toUpperCase(locale)";
                    api.kotlin.jvm.internal.Intrinsics.f(type, o1);
                    o1 = "INT";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.N8.o.P(type, o1, i2, i3, o4);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 3;
                    return iA1;
                case 4:
                    o1 = "CHAR";
                    i1 = api.N8.o.P(type, o1, i2, i3, o4);
                    if (i1 != 0) { block = 16; continue; }
                case 5:
                    o1 = "CLOB";
                    i1 = api.N8.o.P(type, o1, i2, i3, o4);
                    if (i1 != 0) { block = 16; continue; }
                case 6:
                    o1 = "TEXT";
                    i1 = api.N8.o.P(type, o1, i2, i3, o4);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 16; continue;
                case 8:
                    o1 = "BLOB";
                    i1 = api.N8.o.P(type, o1, i2, i3, o4);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    o0 = "REAL";
                    i0 = api.N8.o.P(type, o0, i2, i3, o4);
                    if (i0 != 0) { block = 15; continue; }
                case 11:
                    o0 = "FLOA";
                    i0 = api.N8.o.P(type, o0, i2, i3, o4);
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    o0 = "DOUB";
                    iA1 = api.N8.o.P(type, o0, i2, i3, o4);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    iA1 = 1;
                    return iA1;
                case 15:
                    iA1 = 4;
                    return iA1;
                case 16:
                    return i3;
            }
        }
    }

    /** getAffinity$annotations()V */
    public static void getAffinity$annotations() throws Throwable {
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.room.util.TableInfo$Column ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).primaryKeyPosition;
                    o3 = other;
                    o3 = bridge.Runtime.cast(o3, api.androidx.room.util.TableInfo$Column.class);
                    i3 = ((api.androidx.room.util.TableInfo$Column) o3).primaryKeyPosition;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).name;
                    other = bridge.Runtime.cast(other, api.androidx.room.util.TableInfo$Column.class);
                    o3 = ((api.androidx.room.util.TableInfo$Column) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).notNull;
                    i3 = ((api.androidx.room.util.TableInfo$Column) other).notNull;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).createdFrom;
                    i3 = 2;
                    if (i1 != i0) { block = 15; continue; }
                case 11:
                    i1 = ((api.androidx.room.util.TableInfo$Column) other).createdFrom;
                    if (i1 != i3) { block = 15; continue; }
                case 12:
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).defaultValue;
                    if (o1 == null) { block = 15; continue; }
                case 13:
                    o4 = api.androidx.room.util.TableInfo$Column.Companion;
                    o5 = ((api.androidx.room.util.TableInfo$Column) other).defaultValue;
                    i1 = ((api.androidx.room.util.TableInfo$Column$Companion) o4).defaultValueEquals(o1, o5);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).createdFrom;
                    if (i1 != i3) { block = 20; continue; }
                case 16:
                    i1 = ((api.androidx.room.util.TableInfo$Column) other).createdFrom;
                    if (i1 != i0) { block = 20; continue; }
                case 17:
                    o1 = ((api.androidx.room.util.TableInfo$Column) other).defaultValue;
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    o3 = api.androidx.room.util.TableInfo$Column.Companion;
                    o4 = ((api.androidx.room.util.TableInfo$Column) self).defaultValue;
                    i1 = ((api.androidx.room.util.TableInfo$Column$Companion) o3).defaultValueEquals(o1, o4);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).createdFrom;
                    if (i1 == 0) { block = 27; continue; }
                case 21:
                    i3 = ((api.androidx.room.util.TableInfo$Column) other).createdFrom;
                    if (i1 != i3) { block = 27; continue; }
                case 22:
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).defaultValue;
                    if (o1 == null) { block = 25; continue; }
                case 23:
                    o3 = api.androidx.room.util.TableInfo$Column.Companion;
                    o4 = ((api.androidx.room.util.TableInfo$Column) other).defaultValue;
                    i1 = ((api.androidx.room.util.TableInfo$Column$Companion) o3).defaultValueEquals(o1, o4);
                    if (i1 != 0) { block = 27; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o1 = ((api.androidx.room.util.TableInfo$Column) other).defaultValue;
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).affinity;
                    iA1 = ((api.androidx.room.util.TableInfo$Column) other).affinity;
                    if (i1 != iA1) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    i0 = i2;
                case 30:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.util.TableInfo$Column) self).name;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).affinity;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).notNull;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1231;
                    block = 3; continue;
                case 2:
                    i1 = 1237;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).primaryKeyPosition;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isPrimaryKey()Z */
    public static int isPrimaryKey(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.util.TableInfo$Column) self).primaryKeyPosition;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Column{name=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\', type=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).type;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\', affinity=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).affinity;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "\', notNull=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).notNull;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ", primaryKeyPosition=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.room.util.TableInfo$Column) self).primaryKeyPosition;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ", defaultValue=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.room.util.TableInfo$Column) self).defaultValue;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "undefined";
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\'}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
