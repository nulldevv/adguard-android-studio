package lowered.A8;

/** TypeProjectionImpl.java (A8.n0) */
public final class TypeProjectionImpl {
    /** LA8/x0; */
    public Object a;
    /** LA8/G; */
    public Object b;

    /** <init>(LA8/G;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.A8.TypeProjectionImpl.c(i0);
                case 2:
                    o0 = api.A8.Variance.INVARIANT;
                    ((api.A8.TypeProjectionImpl) self).$init(o0, arg1);
                    return;
            }
        }
    }

    /** <init>(LA8/x0;LA8/G;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.A8.TypeProjectionImpl.c(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.A8.TypeProjectionImpl.c(i0);
                case 4:
                    ((api.A8.TypeProjectionBase) self).$init();
                    ((api.A8.TypeProjectionImpl) self).a = arg1;
                    ((api.A8.TypeProjectionImpl) self).b = arg2;
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    i1 = 4;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 3;
                    i4 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i5 = i3;
                    block = 8; continue;
                case 7:
                    i5 = i4;
                case 8:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 12; continue;
                        case 4: block = 11; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                    }
                case 9:
                    o8 = "projection";
                    ((Object[]) o5)[i7] = o8;
                    block = 13; continue;
                case 10:
                    o8 = "kotlinTypeRefiner";
                    ((Object[]) o5)[i7] = o8;
                    block = 13; continue;
                case 11:
                    ((Object[]) o5)[i7] = o6;
                    block = 13; continue;
                case 12:
                    o8 = "type";
                    ((Object[]) o5)[i7] = o8;
                case 13:
                    i7 = 1;
                    if (arg1 == i1) { block = 17; continue; }
                case 14:
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    ((Object[]) o5)[i7] = o6;
                    block = 18; continue;
                case 16:
                    o6 = "getType";
                    ((Object[]) o5)[i7] = o6;
                    block = 18; continue;
                case 17:
                    o6 = "getProjectionKind";
                    ((Object[]) o5)[i7] = o6;
                case 18:
                    if (arg1 == i3) { block = 24; continue; }
                case 19:
                    if (arg1 == i1) { block = 25; continue; }
                case 20:
                    if (arg1 == i0) { block = 25; continue; }
                case 21:
                    i3 = 6;
                    if (arg1 == i3) { block = 23; continue; }
                case 22:
                    o3 = "<init>";
                    ((Object[]) o5)[i4] = o3;
                    block = 25; continue;
                case 23:
                    o3 = "refine";
                    ((Object[]) o5)[i4] = o3;
                    block = 25; continue;
                case 24:
                    o3 = "replaceType";
                    ((Object[]) o5)[i4] = o3;
                case 25:
                    o2 = api.java.lang.String.format(o2, o5);
                    if (arg1 == i1) { block = 28; continue; }
                case 26:
                    if (arg1 == i0) { block = 28; continue; }
                case 27:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 29; continue;
                case 28:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 29:
                    throw (Throwable) oA0;
            }
        }
    }

    /** a()LA8/x0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeProjectionImpl) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.A8.TypeProjectionImpl.c(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getType()LA8/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeProjectionImpl) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.A8.TypeProjectionImpl.c(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** q(LB8/g;)LA8/l0; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.A8.TypeProjectionImpl.c(i0);
                case 2:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = ((api.A8.TypeProjectionImpl) self).a;
                    o2 = ((api.A8.TypeProjectionImpl) self).b;
                    arg1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o2);
                    ((api.A8.TypeProjectionImpl) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }
}
