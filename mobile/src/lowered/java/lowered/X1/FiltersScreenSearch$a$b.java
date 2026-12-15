package lowered.X1;

/** FiltersScreenSearch.kt (X1.t$a$b) */
public final class FiltersScreenSearch$a$b {
    /** LX1/t$a$b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.FiltersScreenSearch$a$b.$allocate();
        ((api.X1.FiltersScreenSearch$a$b) o0).$init();
        api.X1.FiltersScreenSearch$a$b.a = o0;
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
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(row, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(query, o0);
                    row = ((api.o2.SettingRow) row).b();
                    row = ((api.o2.SettingDescriptor) row).getKey();
                    iA2 = (row instanceof api.o2.SettingKey$b ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    row = bridge.Runtime.cast(row, api.o2.SettingKey$b.class);
                    block = 3; continue;
                case 2:
                    row = o0;
                case 3:
                    iA2 = 0;
                    query = null;
                    if (parsedQuery == null) { block = 13; continue; }
                case 4:
                    parsedQuery = ((api.X1.FiltersScreenSearch$b) parsedQuery).b();
                    if (parsedQuery == null) { block = 13; continue; }
                case 5:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    parsedQuery = ((api.java.lang.Iterable) parsedQuery).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) parsedQuery).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) parsedQuery).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.N8.o.m(o2);
                    if (o2 == null) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 6; continue;
                case 9:
                    if (row == null) { block = 11; continue; }
                case 10:
                    iA1 = ((api.o2.SettingKey$b) row).a();
                    o0 = api.java.lang.Integer.valueOf(iA1);
                case 11:
                    iA1 = api.f7.q.b0(o1, o0);
                    iA3 = 1;
                    if (iA1 != iA3) { block = 13; continue; }
                case 12:
                    iA2 = iA3;
                case 13:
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
                    iA1 = (other instanceof api.X1.FiltersScreenSearch$a$b ? 1 : 0);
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
        i0 = 0x16a6ea79;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Ids";
        return o0;
    }
}
