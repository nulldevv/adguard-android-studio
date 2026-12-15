package lowered.T7;

/** SignaturePropagator.java (T7.j$a) */
public final class SignaturePropagator$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    switch (arg1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    o2 = "method";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 2:
                    o2 = "signatureErrors";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 3:
                    o2 = "descriptor";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 4:
                    o2 = "typeParameters";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 5:
                    o2 = "valueParameters";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 6:
                    o2 = "returnType";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 7:
                    o2 = "owner";
                    ((Object[]) o0)[i1] = o2;
                case 8:
                    i1 = 1;
                    o2 = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 5;
                    i2 = 2;
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    i1 = 6;
                    if (arg1 == i1) { block = 11; continue; }
                case 10:
                    oA0 = "resolvePropagatedSignature";
                    ((Object[]) o0)[i2] = oA0;
                    block = 12; continue;
                case 11:
                    oA0 = "reportSignatureErrors";
                    ((Object[]) o0)[i2] = oA0;
                case 12:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** a(LJ7/b;Ljava/util/List;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 5;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 6;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Should not be called";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LZ7/r;LJ7/e;LA8/G;LA8/G;Ljava/util/List;Ljava/util/List;)LT7/j$b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    iA1 = 2;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    iA1 = 4;
                    api.T7.SignaturePropagator$a.c(iA1);
                case 10:
                    arg1 = api.T7.SignaturePropagator$b.$allocate();
                    o5 = api.java.util.Collections.emptyList();
                    i6 = 0;
                    o6 = null;
                    o0 = arg1;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    o4 = arg6;
                    ((api.T7.SignaturePropagator$b) o0).$init(o1, o2, o3, o4, o5, i6);
                    return arg1;
            }
        }
    }
}
