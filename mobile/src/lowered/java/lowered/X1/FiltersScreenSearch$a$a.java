package lowered.X1;

/** FiltersScreenSearch.kt (X1.t$a$a) */
public final class FiltersScreenSearch$a$a {
    /** LX1/t$a$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.FiltersScreenSearch$a$a.$allocate();
        ((api.X1.FiltersScreenSearch$a$a) o0).$init();
        api.X1.FiltersScreenSearch$a$a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.X1.FiltersScreenSearch$a) self).$init(o0);
        return;
    }

    /** a(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z */
    public static int a(Object self, Object row, Object query, Object parsedQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(row, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(query, o0);
                    row = ((api.o2.SettingRow) row).b();
                    row = ((api.o2.SettingDescriptor) row).getCategory();
                    row = ((api.o2.SettingCategory) row).getEntryKey();
                    iA2 = (row instanceof api.o2.SettingKey$c ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    row = bridge.Runtime.cast(row, api.o2.SettingKey$c.class);
                    block = 3; continue;
                case 2:
                    row = o0;
                case 3:
                    iA2 = 0;
                    query = null;
                    if (parsedQuery == null) { block = 16; continue; }
                case 4:
                    parsedQuery = ((api.X1.FiltersScreenSearch$b) parsedQuery).b();
                    if (parsedQuery == null) { block = 16; continue; }
                case 5:
                    i1 = ((api.java.util.Collection) parsedQuery).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 16; continue;
                case 7:
                    parsedQuery = ((api.java.lang.Iterable) parsedQuery).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) parsedQuery).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) parsedQuery).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (row == null) { block = 8; continue; }
                case 10:
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Companion;
                    i3 = ((api.o2.SettingKey$c) row).a();
                    i4 = 2;
                    o2 = api.x5.Countable$a.ofOrNull$default(o2, i3, o0, i4, o0);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.filter.FilterGroup.class);
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.lang.Enum) o2).name();
                    block = 13; continue;
                case 12:
                    o2 = o0;
                case 13:
                    if (o2 == null) { block = 8; continue; }
                case 14:
                    i3 = 1;
                    i1 = api.N8.o.x(o2, o1, i3);
                    if (i1 != i3) { block = 8; continue; }
                case 15:
                    iA2 = i3;
                case 16:
                    return iA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (other instanceof api.X1.FiltersScreenSearch$a$a ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    other = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x8805e00;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Group";
        return o0;
    }
}
