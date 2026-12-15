package lowered.X1;

/** FiltersScreenSearch.kt (X1.t$a$c) */
public final class FiltersScreenSearch$a$c {
    /** LX1/t$a$c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.FiltersScreenSearch$a$c.$allocate();
        ((api.X1.FiltersScreenSearch$a$c) o0).$init();
        api.X1.FiltersScreenSearch$a$c.a = o0;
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
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    parsedQuery = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(row, parsedQuery);
                    parsedQuery = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(query, parsedQuery);
                    row = ((api.o2.SettingRow) row).b();
                    row = ((api.o2.SettingDescriptor) row).getTitle();
                    iA3 = (row instanceof api.o2.SettingText$f ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    row = bridge.Runtime.cast(row, api.o2.SettingText$f.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    row = null;
                case 3:
                    iA3 = 0;
                    parsedQuery = null;
                    if (row != null) { block = 5; continue; }
                case 4:
                    return iA3;
                case 5:
                    o0 = ((api.o2.SettingText$f) row).e();
                    i1 = 1;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = api.N8.o.N(o0, query, i1);
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    row = ((api.o2.SettingText$f) row).f();
                    iA1 = api.N8.o.N(row, query, i1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA3 = i1;
                case 10:
                    return iA3;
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
                    iA1 = (other instanceof api.X1.FiltersScreenSearch$a$c ? 1 : 0);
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
        i0 = -1103585558;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Name";
        return o0;
    }
}
