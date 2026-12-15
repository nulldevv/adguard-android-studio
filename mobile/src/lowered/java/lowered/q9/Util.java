package lowered.q9;

/** Util.java (q9.l) */
public final class Util {
    /** Lq9/l$b; */
    public static Object a;
    public static boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/Class; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q9.Util.b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.q9.Util$b) o0).getClassContext();
                    o1 = api.q9.Util.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.java.lang.Class) o3).getName();
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i1) { block = 10; continue; }
                case 8:
                    i2 = i2 + 2;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i1) { block = 10; continue; }
                case 9:
                    o0 = ((Object[]) o0)[i2];
                    return o0;
                case 10:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Lq9/l$b; */
    public static Object b() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q9.Util.a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = api.q9.Util.b;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    o0 = api.q9.Util.e();
                    api.q9.Util.a = o0;
                    i1 = 1;
                    api.q9.Util.b = i1;
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.System.err;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "SLF4J: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.PrintStream) o0).println(arg1);
        return;
    }

    /** d(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.err;
        ((api.java.io.PrintStream) o0).println(arg1);
        arg1 = "Reported exception:";
        ((api.java.io.PrintStream) o0).println(arg1);
        ((api.java.lang.Throwable) arg2).printStackTrace();
        return;
    }

    /** e()Lq9/l$b; */
    public static Object e() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.q9.Util$b.$allocate();
                        ((api.q9.Util$b) o1).$init(o0);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.q9.Util.g(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    o0 = "true";
                    iA0 = ((api.java.lang.String) arg1).equalsIgnoreCase(o0);
                    return iA0;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    try {
                        arg1 = api.java.lang.System.getProperty(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "null input";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
