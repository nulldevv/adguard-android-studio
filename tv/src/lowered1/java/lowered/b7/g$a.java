package lowered.b7;

/** b7.g$a */
public final class g$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** f(I)V */
    public static void f(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    switch (arg1) {
                        case 1: block = 6; continue;
                        case 2: block = 5; continue;
                        case 3: block = 4; continue;
                        case 4: block = 5; continue;
                        case 5: block = 3; continue;
                        case 6: block = 5; continue;
                        case 7: block = 2; continue;
                        case 8: block = 5; continue;
                    }
                case 1:
                    o2 = "fqName";
                    ((Object[]) o0)[i1] = o2;
                    block = 7; continue;
                case 2:
                    o2 = "javaClass";
                    ((Object[]) o0)[i1] = o2;
                    block = 7; continue;
                case 3:
                    o2 = "field";
                    ((Object[]) o0)[i1] = o2;
                    block = 7; continue;
                case 4:
                    o2 = "element";
                    ((Object[]) o0)[i1] = o2;
                    block = 7; continue;
                case 5:
                    o2 = "descriptor";
                    ((Object[]) o0)[i1] = o2;
                    block = 7; continue;
                case 6:
                    o2 = "member";
                    ((Object[]) o0)[i1] = o2;
                case 7:
                    i1 = 1;
                    o2 = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 2;
                    switch (arg1) {
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 11; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 9; continue;
                    }
                case 8:
                    oA0 = "getClassResolvedFromSource";
                    ((Object[]) o0)[i1] = oA0;
                    block = 13; continue;
                case 9:
                    oA0 = "recordClass";
                    ((Object[]) o0)[i1] = oA0;
                    block = 13; continue;
                case 10:
                    oA0 = "recordField";
                    ((Object[]) o0)[i1] = oA0;
                    block = 13; continue;
                case 11:
                    oA0 = "recordConstructor";
                    ((Object[]) o0)[i1] = oA0;
                    block = 13; continue;
                case 12:
                    oA0 = "recordMethod";
                    ((Object[]) o0)[i1] = oA0;
                case 13:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** a(Lh7/l;LR6/l;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 3;
                    api.b7.g$a.f(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 4;
                    api.b7.g$a.f(iA1);
                case 4:
                    return;
            }
        }
    }

    /** b(Lh7/n;LR6/V;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 5;
                    api.b7.g$a.f(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 6;
                    api.b7.g$a.f(iA1);
                case 4:
                    return;
            }
        }
    }

    /** c(Lh7/q;LR6/a0;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    api.b7.g$a.f(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 2;
                    api.b7.g$a.f(iA1);
                case 4:
                    return;
            }
        }
    }

    /** d(Lq7/c;)LR6/e; */
    public static Object d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    api.b7.g$a.f(iA1);
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Lh7/g;LR6/e;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 7;
                    api.b7.g$a.f(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 8;
                    api.b7.g$a.f(iA1);
                case 4:
                    return;
            }
        }
    }
}
