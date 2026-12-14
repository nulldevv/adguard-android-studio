package lowered.u9;

/** u9.n0 */
public final class n0 {
    /** Ljava/util/Map; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        api.u9.n0.b();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.n0.a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** b()V */
    public static void b() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsjava.options";
                    o0 = api.java.lang.System.getProperty(o0);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = api.java.util.StringTokenizer.$allocate();
                    o2 = ",";
                    ((api.java.util.StringTokenizer) o1).$init(o0, o2);
                case 2:
                    i0 = ((api.java.util.StringTokenizer) o1).hasMoreTokens();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.StringTokenizer) o1).nextToken();
                    i2 = 61;
                    i2 = ((api.java.lang.String) o0).indexOf(i2);
                    i3 = -1;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    api.u9.n0.c(o0);
                    block = 2; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                    o3 = ((api.java.lang.String) o0).substring(i3, i2);
                    i2 = i2 + 1;
                    o0 = ((api.java.lang.String) o0).substring(i2);
                    api.u9.n0.d(o3, o0);
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.n0.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.u9.n0.a = o0;
                case 2:
                    o0 = api.u9.n0.a;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                    o1 = "true";
                    ((api.java.util.Map) o0).put(arg1, o1);
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.n0.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.u9.n0.a = o0;
                case 2:
                    o0 = api.u9.n0.a;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                    arg2 = ((api.java.lang.String) arg2).toLowerCase();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return;
            }
        }
    }
}
