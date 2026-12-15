package lowered.j2;

/** Utils.kt (j2.i) */
public final class Utils {
    /** Lj2/i; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.j2.Utils.$allocate();
        ((api.j2.Utils) o0).$init();
        api.j2.Utils.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Byte;)Ljava/lang/String; */
    public static Object a(Object query) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (query == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Byte) query).byteValue();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    query = "integration info";
                    block = 9; continue;
                case 3:
                    if (query == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Byte) query).byteValue();
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    query = "core functionality state\'";
                    block = 9; continue;
                case 6:
                    if (query != null) { block = 8; continue; }
                case 7:
                    query = "null";
                    block = 9; continue;
                case 8:
                    query = "unknown value";
                case 9:
                    return query;
            }
        }
    }
}
