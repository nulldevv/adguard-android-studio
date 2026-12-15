package lowered.androidx.room.util;

/** TableInfo.kt (androidx.room.util.TableInfo$Index) */
public final class TableInfo$Index {
    /** Landroidx/room/util/TableInfo$Index$Companion; */
    public static Object Companion;
    public static final String DEFAULT_PREFIX = "index_";
    /** Ljava/util/List; */
    public Object columns;
    public String name;
    /** Ljava/util/List; */
    public Object orders;
    public boolean unique;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.util.TableInfo$Index$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.util.TableInfo$Index$Companion) o0).$init(o1);
        api.androidx.room.util.TableInfo$Index.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ZLjava/util/List;)V */
    public static void initialize(Object self, Object name, int unique, Object columns) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "columns";
                    api.kotlin.jvm.internal.Intrinsics.f(columns, o0);
                    i0 = ((api.java.util.List) columns).size();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = api.androidx.room.Index$Order.ASC;
                    o3 = ((api.java.lang.Enum) o3).name();
                    ((api.java.util.ArrayList) o1).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.room.util.TableInfo$Index) self).$init(name, unique, columns, o1);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object name, int unique, Object columns, Object orders) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "columns";
                    api.kotlin.jvm.internal.Intrinsics.f(columns, o0);
                    o0 = "orders";
                    api.kotlin.jvm.internal.Intrinsics.f(orders, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.room.util.TableInfo$Index) self).name = name;
                    ((api.androidx.room.util.TableInfo$Index) self).unique = unique;
                    ((api.androidx.room.util.TableInfo$Index) self).columns = columns;
                    ((api.androidx.room.util.TableInfo$Index) self).orders = orders;
                    iA1 = ((api.java.util.Collection) orders).isEmpty();
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.util.List) columns).size();
                    orders = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) orders).$init(iA1);
                    unique = 0;
                    oA2 = null;
                case 2:
                    if (unique >= iA1) { block = 4; continue; }
                case 3:
                    columns = api.androidx.room.Index$Order.ASC;
                    columns = ((api.java.lang.Enum) columns).name();
                    ((api.java.util.ArrayList) orders).add(columns);
                    unique = unique + 1;
                    block = 2; continue;
                case 4:
                    ((api.androidx.room.util.TableInfo$Index) self).orders = orders;
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != other) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (other instanceof api.androidx.room.util.TableInfo$Index ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.androidx.room.util.TableInfo$Index) self).unique;
                    other = bridge.Runtime.cast(other, api.androidx.room.util.TableInfo$Index.class);
                    i2 = ((api.androidx.room.util.TableInfo$Index) other).unique;
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).columns;
                    o2 = ((api.androidx.room.util.TableInfo$Index) other).columns;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).orders;
                    o2 = ((api.androidx.room.util.TableInfo$Index) other).orders;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).name;
                    o2 = "index_";
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i0 = api.V7.o.K(o0, o2, i1, i3, o4);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    other = ((api.androidx.room.util.TableInfo$Index) other).name;
                    iA1 = api.V7.o.K(other, o2, i1, i3, o4);
                    block = 13; continue;
                case 12:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).name;
                    other = ((api.androidx.room.util.TableInfo$Index) other).name;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                case 13:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).name;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    o3 = "index_";
                    i4 = 0;
                    o4 = null;
                    i0 = api.V7.o.K(o0, o3, i4, i1, o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1184239155;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.room.util.TableInfo$Index) self).name;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    i1 = ((api.androidx.room.util.TableInfo$Index) self).unique;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.room.util.TableInfo$Index) self).columns;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.room.util.TableInfo$Index) self).orders;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Index{name=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo$Index) self).name;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\', unique=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.room.util.TableInfo$Index) self).unique;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", columns=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo$Index) self).columns;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", orders=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.room.util.TableInfo$Index) self).orders;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "\'}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
