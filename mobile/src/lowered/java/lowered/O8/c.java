package lowered.O8;

/** O8.c */
public final class c {
    public static boolean a;
    /** [Ljava/lang/ThreadLocal; */
    public static Object[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    o1 = new api.java.lang.ThreadLocal[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o3).$init();
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    api.O8.c.b = o1;
                    return;
            }
        }
    }

    /** a()Z */
    public static int a() throws Throwable {
        int i0 = 0;
        i0 = api.O8.c.a;
        return i0;
    }
}
