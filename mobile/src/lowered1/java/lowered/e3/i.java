package lowered.e3;

/** e3.i */
public final class i {
    /** Le3/i; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e3.i.$allocate();
        ((api.e3.i) o0).$init();
        api.e3.i.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Byte;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Byte) arg1).byteValue();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = "integration info";
                    block = 9; continue;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Byte) arg1).byteValue();
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    arg1 = "core functionality state\'";
                    block = 9; continue;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = "null";
                    block = 9; continue;
                case 8:
                    arg1 = "unknown value";
                case 9:
                    return arg1;
            }
        }
    }
}
