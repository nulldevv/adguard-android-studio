package lowered.j9;

/** j9.d */
public final class d {

    /** a(Ljava/lang/String;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** b(Z)V */
    public static void b(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Must be false";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** c(ZLjava/lang/String;)V */
    public static void c(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }

    /** d(Z)V */
    public static void d(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Must be true";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** e(ZLjava/lang/String;)V */
    public static void e(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }

    /** f([Ljava/lang/Object;)V */
    public static void f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "Array must not contain any null objects";
        api.j9.d.g(arg1, o0);
        return;
    }

    /** g([Ljava/lang/Object;Ljava/lang/String;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).length();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "String must not be empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/lang/String;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).length();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ljava/lang/Object;)V */
    public static void j(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Object must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
