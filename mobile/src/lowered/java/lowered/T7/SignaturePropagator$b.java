package lowered.T7;

/** SignaturePropagator.java (T7.j$b) */
public final class SignaturePropagator$b {
    /** LA8/G; */
    public Object a;
    /** LA8/G; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;

    /** <init>(LA8/G;LA8/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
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
                    api.T7.SignaturePropagator$b.a(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.T7.SignaturePropagator$b.a(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.T7.SignaturePropagator$b.a(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.T7.SignaturePropagator$b.a(i0);
                case 8:
                    ((api.java.lang.Object) self).$init();
                    ((api.T7.SignaturePropagator$b) self).a = arg1;
                    ((api.T7.SignaturePropagator$b) self).b = arg2;
                    ((api.T7.SignaturePropagator$b) self).c = arg3;
                    ((api.T7.SignaturePropagator$b) self).d = arg4;
                    ((api.T7.SignaturePropagator$b) self).e = arg5;
                    ((api.T7.SignaturePropagator$b) self).f = arg6;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    i1 = 6;
                    i2 = 5;
                    i3 = 4;
                    if (arg1 == i3) { block = 5; continue; }
                case 1:
                    if (arg1 == i2) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 6; continue;
                case 5:
                    o4 = "@NotNull method %s.%s must not return null";
                case 6:
                    i5 = 2;
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i6 = 3;
                    block = 12; continue;
                case 11:
                    i6 = i5;
                case 12:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 14; continue;
                        case 6: block = 14; continue;
                        case 7: block = 14; continue;
                    }
                case 13:
                    o9 = "returnType";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 14:
                    ((Object[]) o6)[i8] = o7;
                    block = 18; continue;
                case 15:
                    o9 = "signatureErrors";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 16:
                    o9 = "typeParameters";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 17:
                    o9 = "valueParameters";
                    ((Object[]) o6)[i8] = o9;
                case 18:
                    i8 = 1;
                    if (arg1 == i3) { block = 26; continue; }
                case 19:
                    if (arg1 == i2) { block = 25; continue; }
                case 20:
                    if (arg1 == i1) { block = 24; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 23:
                    o7 = "getErrors";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 24:
                    o7 = "getTypeParameters";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 25:
                    o7 = "getValueParameters";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 26:
                    o7 = "getReturnType";
                    ((Object[]) o6)[i8] = o7;
                case 27:
                    if (arg1 == i3) { block = 32; continue; }
                case 28:
                    if (arg1 == i2) { block = 32; continue; }
                case 29:
                    if (arg1 == i1) { block = 32; continue; }
                case 30:
                    if (arg1 == i0) { block = 32; continue; }
                case 31:
                    o7 = "<init>";
                    ((Object[]) o6)[i5] = o7;
                case 32:
                    o4 = api.java.lang.String.format(o4, o6);
                    if (arg1 == i3) { block = 37; continue; }
                case 33:
                    if (arg1 == i2) { block = 37; continue; }
                case 34:
                    if (arg1 == i1) { block = 37; continue; }
                case 35:
                    if (arg1 == i0) { block = 37; continue; }
                case 36:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 38; continue;
                case 37:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 38:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T7.SignaturePropagator$b) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.T7.SignaturePropagator$b.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c()LA8/G; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T7.SignaturePropagator$b) self).b;
        return o0;
    }

    /** d()LA8/G; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T7.SignaturePropagator$b) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.T7.SignaturePropagator$b.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T7.SignaturePropagator$b) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.T7.SignaturePropagator$b.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T7.SignaturePropagator$b) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.T7.SignaturePropagator$b.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.T7.SignaturePropagator$b) self).f;
        return i0;
    }
}
