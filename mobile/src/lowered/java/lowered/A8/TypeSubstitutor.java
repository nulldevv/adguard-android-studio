package lowered.A8;

/** TypeSubstitutor.java (A8.q0) */
public final class TypeSubstitutor {
    /** LA8/q0; */
    public static Object b;
    /** LA8/o0; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.A8.TypeSubstitution$o0.b;
        o0 = api.A8.TypeSubstitutor.g(o0);
        api.A8.TypeSubstitutor.b = o0;
        return;
    }

    /** <init>(LA8/o0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.A8.TypeSubstitutor) self).a = arg1;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 37;
                    i1 = 34;
                    i2 = 8;
                    i3 = 1;
                    i4 = 2;
                    if (arg1 == i3) { block = 10; continue; }
                case 1:
                    if (arg1 == i4) { block = 10; continue; }
                case 2:
                    if (arg1 == i2) { block = 10; continue; }
                case 3:
                    if (arg1 == i1) { block = 10; continue; }
                case 4:
                    if (arg1 == i0) { block = 10; continue; }
                case 5:
                    switch (arg1) {
                        case 11: block = 10; continue;
                        case 12: block = 10; continue;
                        case 13: block = 10; continue;
                    }
                case 6:
                    switch (arg1) {
                        case 19: block = 10; continue;
                        case 20: block = 10; continue;
                        case 21: block = 10; continue;
                        case 22: block = 10; continue;
                        case 23: block = 10; continue;
                        case 24: block = 10; continue;
                        case 25: block = 10; continue;
                    }
                case 7:
                    switch (arg1) {
                        case 29: block = 10; continue;
                        case 30: block = 10; continue;
                        case 31: block = 10; continue;
                        case 32: block = 10; continue;
                    }
                case 8:
                    switch (arg1) {
                        case 40: block = 10; continue;
                        case 41: block = 10; continue;
                        case 42: block = 10; continue;
                    }
                case 9:
                    o5 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 11; continue;
                case 10:
                    o5 = "@NotNull method %s.%s must not return null";
                case 11:
                    if (arg1 == i3) { block = 21; continue; }
                case 12:
                    if (arg1 == i4) { block = 21; continue; }
                case 13:
                    if (arg1 == i2) { block = 21; continue; }
                case 14:
                    if (arg1 == i1) { block = 21; continue; }
                case 15:
                    if (arg1 == i0) { block = 21; continue; }
                case 16:
                    switch (arg1) {
                        case 11: block = 21; continue;
                        case 12: block = 21; continue;
                        case 13: block = 21; continue;
                    }
                case 17:
                    switch (arg1) {
                        case 19: block = 21; continue;
                        case 20: block = 21; continue;
                        case 21: block = 21; continue;
                        case 22: block = 21; continue;
                        case 23: block = 21; continue;
                        case 24: block = 21; continue;
                        case 25: block = 21; continue;
                    }
                case 18:
                    switch (arg1) {
                        case 29: block = 21; continue;
                        case 30: block = 21; continue;
                        case 31: block = 21; continue;
                        case 32: block = 21; continue;
                    }
                case 19:
                    switch (arg1) {
                        case 40: block = 21; continue;
                        case 41: block = 21; continue;
                        case 42: block = 21; continue;
                    }
                case 20:
                    i6 = 3;
                    block = 22; continue;
                case 21:
                    i6 = i4;
                case 22:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 37; continue;
                        case 2: block = 37; continue;
                        case 3: block = 36; continue;
                        case 4: block = 35; continue;
                        case 5: block = 34; continue;
                        case 6: block = 33; continue;
                        case 7: block = 23; continue;
                        case 8: block = 37; continue;
                        case 9: block = 32; continue;
                        case 10: block = 31; continue;
                        case 11: block = 37; continue;
                        case 12: block = 37; continue;
                        case 13: block = 37; continue;
                        case 14: block = 32; continue;
                        case 15: block = 31; continue;
                        case 16: block = 30; continue;
                        case 17: block = 30; continue;
                        case 18: block = 29; continue;
                        case 19: block = 37; continue;
                        case 20: block = 37; continue;
                        case 21: block = 37; continue;
                        case 22: block = 37; continue;
                        case 23: block = 37; continue;
                        case 24: block = 37; continue;
                        case 25: block = 37; continue;
                        case 26: block = 28; continue;
                        case 27: block = 27; continue;
                        case 28: block = 29; continue;
                        case 29: block = 37; continue;
                        case 30: block = 37; continue;
                        case 31: block = 37; continue;
                        case 32: block = 37; continue;
                        case 33: block = 26; continue;
                        case 34: block = 37; continue;
                        case 35: block = 25; continue;
                        case 36: block = 30; continue;
                        case 37: block = 37; continue;
                        case 38: block = 25; continue;
                        case 39: block = 24; continue;
                        case 40: block = 37; continue;
                        case 41: block = 37; continue;
                        case 42: block = 37; continue;
                    }
                case 23:
                    o9 = "substitution";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 24:
                    o9 = "projectionKind";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 25:
                    o9 = "typeParameterVariance";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 26:
                    o9 = "annotations";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 27:
                    o9 = "substituted";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 28:
                    o9 = "originalType";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 29:
                    o9 = "originalProjection";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 30:
                    o9 = "typeProjection";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 31:
                    o9 = "howThisTypeIsUsed";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 32:
                    o9 = "type";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 33:
                    o9 = "context";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 34:
                    o9 = "substitutionContext";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 35:
                    o9 = "second";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 36:
                    o9 = "first";
                    ((Object[]) o6)[i8] = o9;
                    block = 38; continue;
                case 37:
                    ((Object[]) o6)[i8] = o7;
                case 38:
                    o8 = "safeSubstitute";
                    o9 = "unsafeSubstitute";
                    o10 = "projectedTypeForConflictedTypeWithUnsafeVariance";
                    o11 = "filterOutUnsafeVariance";
                    o12 = "combine";
                    if (arg1 == i3) { block = 55; continue; }
                case 39:
                    if (arg1 == i4) { block = 54; continue; }
                case 40:
                    if (arg1 == i2) { block = 53; continue; }
                case 41:
                    if (arg1 == i1) { block = 52; continue; }
                case 42:
                    if (arg1 == i0) { block = 51; continue; }
                case 43:
                    switch (arg1) {
                        case 11: block = 50; continue;
                        case 12: block = 50; continue;
                        case 13: block = 50; continue;
                    }
                case 44:
                    switch (arg1) {
                        case 19: block = 49; continue;
                        case 20: block = 49; continue;
                        case 21: block = 49; continue;
                        case 22: block = 49; continue;
                        case 23: block = 49; continue;
                        case 24: block = 49; continue;
                        case 25: block = 49; continue;
                    }
                case 45:
                    switch (arg1) {
                        case 29: block = 48; continue;
                        case 30: block = 48; continue;
                        case 31: block = 48; continue;
                        case 32: block = 48; continue;
                    }
                case 46:
                    switch (arg1) {
                        case 40: block = 51; continue;
                        case 41: block = 51; continue;
                        case 42: block = 51; continue;
                    }
                case 47:
                    ((Object[]) o6)[i3] = o7;
                    block = 56; continue;
                case 48:
                    ((Object[]) o6)[i3] = o10;
                    block = 56; continue;
                case 49:
                    ((Object[]) o6)[i3] = o9;
                    block = 56; continue;
                case 50:
                    ((Object[]) o6)[i3] = o8;
                    block = 56; continue;
                case 51:
                    ((Object[]) o6)[i3] = o12;
                    block = 56; continue;
                case 52:
                    ((Object[]) o6)[i3] = o11;
                    block = 56; continue;
                case 53:
                    o7 = "getSubstitution";
                    ((Object[]) o6)[i3] = o7;
                    block = 56; continue;
                case 54:
                    o7 = "replaceWithContravariantApproximatingSubstitution";
                    ((Object[]) o6)[i3] = o7;
                    block = 56; continue;
                case 55:
                    o7 = "replaceWithNonApproximatingSubstitution";
                    ((Object[]) o6)[i3] = o7;
                case 56:
                    switch (arg1) {
                        case 1: block = 67; continue;
                        case 2: block = 67; continue;
                        case 3: block = 66; continue;
                        case 4: block = 66; continue;
                        case 5: block = 57; continue;
                        case 6: block = 57; continue;
                        case 7: block = 65; continue;
                        case 8: block = 67; continue;
                        case 9: block = 64; continue;
                        case 10: block = 64; continue;
                        case 11: block = 67; continue;
                        case 12: block = 67; continue;
                        case 13: block = 67; continue;
                        case 14: block = 63; continue;
                        case 15: block = 63; continue;
                        case 16: block = 63; continue;
                        case 17: block = 62; continue;
                        case 18: block = 61; continue;
                        case 19: block = 67; continue;
                        case 20: block = 67; continue;
                        case 21: block = 67; continue;
                        case 22: block = 67; continue;
                        case 23: block = 67; continue;
                        case 24: block = 67; continue;
                        case 25: block = 67; continue;
                        case 26: block = 60; continue;
                        case 27: block = 60; continue;
                        case 28: block = 60; continue;
                        case 29: block = 67; continue;
                        case 30: block = 67; continue;
                        case 31: block = 67; continue;
                        case 32: block = 67; continue;
                        case 33: block = 59; continue;
                        case 34: block = 67; continue;
                        case 35: block = 58; continue;
                        case 36: block = 58; continue;
                        case 37: block = 67; continue;
                        case 38: block = 58; continue;
                        case 39: block = 58; continue;
                        case 40: block = 67; continue;
                        case 41: block = 67; continue;
                        case 42: block = 67; continue;
                    }
                case 57:
                    o7 = "create";
                    ((Object[]) o6)[i4] = o7;
                    block = 67; continue;
                case 58:
                    ((Object[]) o6)[i4] = o12;
                    block = 67; continue;
                case 59:
                    ((Object[]) o6)[i4] = o11;
                    block = 67; continue;
                case 60:
                    ((Object[]) o6)[i4] = o10;
                    block = 67; continue;
                case 61:
                    ((Object[]) o6)[i4] = o9;
                    block = 67; continue;
                case 62:
                    o7 = "substituteWithoutApproximation";
                    ((Object[]) o6)[i4] = o7;
                    block = 67; continue;
                case 63:
                    o7 = "substitute";
                    ((Object[]) o6)[i4] = o7;
                    block = 67; continue;
                case 64:
                    ((Object[]) o6)[i4] = o8;
                    block = 67; continue;
                case 65:
                    o7 = "<init>";
                    ((Object[]) o6)[i4] = o7;
                    block = 67; continue;
                case 66:
                    o7 = "createChainedSubstitutor";
                    ((Object[]) o6)[i4] = o7;
                case 67:
                    o5 = api.java.lang.String.format(o5, o6);
                    if (arg1 == i3) { block = 77; continue; }
                case 68:
                    if (arg1 == i4) { block = 77; continue; }
                case 69:
                    if (arg1 == i2) { block = 77; continue; }
                case 70:
                    if (arg1 == i1) { block = 77; continue; }
                case 71:
                    if (arg1 == i0) { block = 77; continue; }
                case 72:
                    switch (arg1) {
                        case 11: block = 77; continue;
                        case 12: block = 77; continue;
                        case 13: block = 77; continue;
                    }
                case 73:
                    switch (arg1) {
                        case 19: block = 77; continue;
                        case 20: block = 77; continue;
                        case 21: block = 77; continue;
                        case 22: block = 77; continue;
                        case 23: block = 77; continue;
                        case 24: block = 77; continue;
                        case 25: block = 77; continue;
                    }
                case 74:
                    switch (arg1) {
                        case 29: block = 77; continue;
                        case 30: block = 77; continue;
                        case 31: block = 77; continue;
                        case 32: block = 77; continue;
                    }
                case 75:
                    switch (arg1) {
                        case 40: block = 77; continue;
                        case 41: block = 77; continue;
                        case 42: block = 77; continue;
                    }
                case 76:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o5);
                    block = 78; continue;
                case 77:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o5);
                case 78:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(ILA8/l0;LA8/o0;)V */
    public static void b(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Recursion too deep. Most likely infinite loop while substituting ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = api.A8.TypeSubstitutor.o(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; substitution: ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = api.A8.TypeSubstitutor.o(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }

    /** c(LA8/x0;LA8/l0;)LA8/x0; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 35;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 36;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    i0 = ((api.A8.TypeProjection) arg2).b();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = api.A8.Variance.OUT_VARIANCE;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 37;
                    api.A8.TypeSubstitutor.a(iA1);
                case 7:
                    return arg1;
                case 8:
                    arg2 = ((api.A8.TypeProjection) arg2).a();
                    arg1 = api.A8.TypeSubstitutor.d(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** d(LA8/x0;LA8/x0;)LA8/x0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 38;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 39;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    o0 = api.A8.Variance.INVARIANT;
                    if (arg1 != o0) { block = 8; continue; }
                case 5:
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    iA0 = 40;
                    api.A8.TypeSubstitutor.a(iA0);
                case 7:
                    return arg2;
                case 8:
                    if (arg2 != o0) { block = 12; continue; }
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    iA1 = 41;
                    api.A8.TypeSubstitutor.a(iA1);
                case 11:
                    return arg1;
                case 12:
                    if (arg1 != arg2) { block = 16; continue; }
                case 13:
                    if (arg2 != null) { block = 15; continue; }
                case 14:
                    iA0 = 42;
                    api.A8.TypeSubstitutor.a(iA0);
                case 15:
                    return arg2;
                case 16:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Variance conflict: type parameter variance \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' and projection kind \'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = "\' cannot be combined";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(LA8/x0;LA8/x0;)LA8/q0$d; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.Variance.IN_VARIANCE;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    o1 = api.A8.Variance.OUT_VARIANCE;
                    if (arg2 != o1) { block = 3; continue; }
                case 2:
                    arg1 = api.A8.TypeSubstitutor$d.OUT_IN_IN_POSITION;
                    return arg1;
                case 3:
                    o1 = api.A8.Variance.OUT_VARIANCE;
                    if (arg1 != o1) { block = 6; continue; }
                case 4:
                    if (arg2 != o0) { block = 6; continue; }
                case 5:
                    arg1 = api.A8.TypeSubstitutor$d.IN_IN_OUT_POSITION;
                    return arg1;
                case 6:
                    arg1 = api.A8.TypeSubstitutor$d.NO_CONFLICT;
                    return arg1;
            }
        }
    }

    /** f(LA8/G;)LA8/q0; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    arg1 = api.A8.TypeSubstitution$i0.i(o0, arg1);
                    arg1 = api.A8.TypeSubstitutor.g(arg1);
                    return arg1;
            }
        }
    }

    /** g(LA8/o0;)LA8/q0; */
    public static Object g(Object arg1) throws Throwable {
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
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    o0 = api.A8.TypeSubstitutor.$allocate();
                    ((api.A8.TypeSubstitutor) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** h(LA8/o0;LA8/o0;)LA8/q0; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    arg1 = api.A8.DisjointKeysUnionTypeSubstitution.i(arg1, arg2);
                    arg1 = api.A8.TypeSubstitutor.g(arg1);
                    return arg1;
            }
        }
    }

    /** i(LK7/g;)LK7/g; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 33;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.Q;
                    i0 = ((api.K7.Annotations$g) arg1).E0(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.K7.Annotations$l.$allocate();
                    o1 = api.A8.TypeSubstitutor$a.$allocate();
                    ((api.A8.TypeSubstitutor$a) o1).$init();
                    ((api.K7.Annotations$l) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** l(LA8/G;LA8/l0;LJ7/g0;LA8/l0;)LA8/l0; */
    public static Object l(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 26;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 27;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 28;
                    api.A8.TypeSubstitutor.a(i0);
                case 6:
                    arg1 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    o0 = api.G7.StandardNames$a.Q;
                    iA0 = ((api.K7.Annotations$g) arg1).E0(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    iA0 = 29;
                    api.A8.TypeSubstitutor.a(iA0);
                case 9:
                    return arg2;
                case 10:
                    arg1 = ((api.A8.TypeProjection) arg2).getType();
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    i0 = (arg1 instanceof api.B8.NewCapturedType$j ? 1 : 0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    return arg2;
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.B8.NewCapturedType$j.class);
                    arg1 = ((api.B8.NewCapturedType$j) arg1).b();
                    o0 = ((api.A8.TypeProjection) arg1).a();
                    arg4 = ((api.A8.TypeProjection) arg4).a();
                    arg4 = api.A8.TypeSubstitutor.e(arg4, o0);
                    o1 = api.A8.TypeSubstitutor$d.OUT_IN_IN_POSITION;
                    if (arg4 != o1) { block = 14; continue; }
                case 13:
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    ((api.A8.TypeProjectionImpl) arg2).$init(arg1);
                    return arg2;
                case 14:
                    if (arg3 != null) { block = 16; continue; }
                case 15:
                    return arg2;
                case 16:
                    arg3 = ((api.J7.TypeParameterDescriptor) arg3).n();
                    arg3 = api.A8.TypeSubstitutor.e(arg3, o0);
                    if (arg3 != o1) { block = 18; continue; }
                case 17:
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    ((api.A8.TypeProjectionImpl) arg2).$init(arg1);
                case 18:
                    return arg2;
            }
        }
    }

    /** o(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    i0 = api.K8.d.a(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[Exception while computing toString(): ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j()LA8/o0; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeSubstitutor) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.A8.TypeSubstitutor.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.A8.TypeSubstitutor) self).a;
        i0 = ((api.A8.TypeSubstitution$o0) o0).f();
        return i0;
    }

    /** m()LA8/q0; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeSubstitutor) self).a;
                    i1 = (o0 instanceof api.A8.TypeSubstitution$E ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.A8.TypeSubstitution$o0) o0).b();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.A8.TypeSubstitutor.$allocate();
                    o1 = api.A8.TypeSubstitution$E.$allocate();
                    o2 = ((api.A8.TypeSubstitutor) self).a;
                    o2 = bridge.Runtime.cast(o2, api.A8.TypeSubstitution$E.class);
                    o2 = ((api.A8.TypeSubstitution$E) o2).j();
                    o3 = ((api.A8.TypeSubstitutor) self).a;
                    o3 = bridge.Runtime.cast(o3, api.A8.TypeSubstitution$E.class);
                    o3 = ((api.A8.TypeSubstitution$E) o3).i();
                    i4 = 0;
                    o4 = null;
                    ((api.A8.TypeSubstitution$E) o1).$init(o2, o3, i4);
                    ((api.A8.TypeSubstitutor) o0).$init(o1);
                    return o0;
                case 4:
                    return self;
            }
        }
    }

    /** n(LA8/G;LA8/x0;)LA8/G; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 10;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    i0 = ((api.A8.TypeSubstitutor) self).k();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA2 = 11;
                    api.A8.TypeSubstitutor.a(iA2);
                case 7:
                    return arg1;
                case 8:
                    try {
                        o0 = api.A8.TypeProjectionImpl.$allocate();
                        ((api.A8.TypeProjectionImpl) o0).$init(arg2, arg1);
                        iA1 = 0;
                        arg1 = null;
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.A8.TypeSubstitutor) self).u(o0, arg1, iA2);
                        arg1 = ((api.A8.TypeProjection) arg1).getType();
                    } catch (caught.A8.TypeSubstitutor$c error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    iA2 = 12;
                    api.A8.TypeSubstitutor.a(iA2);
                case 11:
                    return arg1;
                case 12:
                    arg1 = caughtError;
                    arg2 = api.C8.ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE;
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    arg1 = api.C8.ErrorUtils.d(arg2, arg1);
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    iA2 = 13;
                    api.A8.TypeSubstitutor.a(iA2);
                case 14:
                    return arg1;
            }
        }
    }

    /** p(LA8/G;LA8/x0;)LA8/G; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 15;
                    api.A8.TypeSubstitutor.a(i0);
                case 4:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = ((api.A8.TypeSubstitutor) self).j();
                    arg1 = ((api.A8.TypeSubstitution$o0) o1).g(arg1, arg2);
                    ((api.A8.TypeProjectionImpl) o0).$init(arg2, arg1);
                    arg1 = ((api.A8.TypeSubstitutor) self).q(o0);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                case 7:
                    return arg1;
            }
        }
    }

    /** q(LA8/l0;)LA8/l0; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    arg1 = ((api.A8.TypeSubstitutor) self).t(arg1);
                    o0 = ((api.A8.TypeSubstitutor) self).a;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).a();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.A8.TypeSubstitutor) self).a;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).b();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    o0 = ((api.A8.TypeSubstitutor) self).a;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).b();
                    arg1 = api.G8.b.c(arg1, i0);
                    return arg1;
            }
        }
    }

    /** r(LA8/l0;I)LA8/l0; */
    public static Object r(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeProjection) arg1).getType();
                    o1 = ((api.A8.TypeProjection) arg1).a();
                    o2 = ((api.A8.KotlinType$G) o0).J0();
                    o2 = ((api.A8.TypeConstructor) o2).r();
                    i2 = (o2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.A8.SpecialTypes$T.b(o0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.A8.TypeSubstitutor) self).m();
                    o3 = api.A8.Variance.INVARIANT;
                    arg1 = ((api.A8.TypeSubstitutor) o2).p(arg1, o3);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    o2 = ((api.A8.KotlinType$G) o0).J0();
                    o2 = ((api.A8.TypeConstructor) o2).getParameters();
                    o3 = ((api.A8.KotlinType$G) o0).H0();
                    oA2 = ((api.A8.TypeSubstitutor) self).s(o2, o3, arg2);
                    o2 = ((api.A8.TypeSubstitutor) self).a;
                    o3 = ((api.A8.KotlinType$G) o0).getAnnotations();
                    o2 = ((api.A8.TypeSubstitution$o0) o2).d(o3);
                    oA2 = api.A8.TypeSubstitution$p0.b(o0, oA2, o2);
                    i0 = (oA2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = (arg1 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    oA2 = bridge.Runtime.cast(oA2, api.A8.KotlinType$O.class);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
                    oA2 = api.A8.SpecialTypes$T.j(oA2, arg1);
                case 8:
                    arg1 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) arg1).$init(o1, oA2);
                    return arg1;
            }
        }
    }

    /** s(Ljava/util/List;Ljava/util/List;I)Ljava/util/List; */
    public static Object s(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.List) arg1).size();
                    if (i1 >= i3) { block = 13; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.J7.TypeParameterDescriptor.class);
                    o4 = ((api.java.util.List) arg2).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.A8.TypeProjection.class);
                    i5 = 1;
                    i6 = arg3 + 1;
                    o6 = ((api.A8.TypeSubstitutor) self).u(o4, o3, i6);
                    o7 = api.A8.TypeSubstitutor$b.a;
                    o8 = ((api.J7.TypeParameterDescriptor) o3).n();
                    o9 = ((api.A8.TypeProjection) o6).a();
                    o8 = api.A8.TypeSubstitutor.e(o8, o9);
                    i8 = ((api.java.lang.Enum) o8).ordinal();
                    i7 = ((int[]) o7)[i8];
                    if (i7 == i5) { block = 9; continue; }
                case 3:
                    i8 = 2;
                    if (i7 == i8) { block = 9; continue; }
                case 4:
                    i8 = 3;
                    if (i7 == i8) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o3 = ((api.J7.TypeParameterDescriptor) o3).n();
                    o7 = api.A8.Variance.INVARIANT;
                    if (o3 == o7) { block = 10; continue; }
                case 7:
                    i3 = ((api.A8.TypeProjection) o6).b();
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    o3 = api.A8.TypeProjectionImpl.$allocate();
                    o6 = ((api.A8.TypeProjection) o6).getType();
                    ((api.A8.TypeProjectionImpl) o3).$init(o7, o6);
                    o6 = o3;
                    block = 10; continue;
                case 9:
                    o6 = api.A8.TypeUtils.s(o3);
                case 10:
                    if (o6 == o4) { block = 12; continue; }
                case 11:
                    i2 = i5;
                case 12:
                    ((api.java.util.List) o0).add(o6);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 13:
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    return arg2;
                case 15:
                    return o0;
            }
        }
    }

    /** t(LA8/l0;)LA8/l0; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.A8.TypeSubstitutor.a(i0);
                case 2:
                    i0 = ((api.A8.TypeSubstitutor) self).k();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 5:
                    try {
                        arg1 = ((api.A8.TypeSubstitutor) self).u(arg1, o1, i0);
                    } catch (caught.A8.TypeSubstitutor$c error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** u(LA8/l0;LJ7/g0;I)LA8/l0; */
    public static Object u(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i2 = 18;
                    api.A8.TypeSubstitutor.a(i2);
                case 2:
                    o2 = ((api.A8.TypeSubstitutor) self).a;
                    api.A8.TypeSubstitutor.b(arg3, arg1, o2);
                    i2 = ((api.A8.TypeProjection) arg1).b();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o2 = ((api.A8.TypeProjection) arg1).getType();
                    i3 = (o2 instanceof api.A8.TypeWithEnhancement$u0 ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.A8.TypeWithEnhancement$u0.class);
                    o0 = ((api.A8.TypeWithEnhancement$u0) o2).getOrigin();
                    o2 = ((api.A8.TypeWithEnhancement$u0) o2).G();
                    o3 = api.A8.TypeProjectionImpl.$allocate();
                    o4 = ((api.A8.TypeProjection) arg1).a();
                    ((api.A8.TypeProjectionImpl) o3).$init(o4, o0);
                    arg3 = arg3 + i1;
                    arg2 = ((api.A8.TypeSubstitutor) self).u(o3, arg2, arg3);
                    arg3 = ((api.A8.TypeProjection) arg2).b();
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    return arg2;
                case 7:
                    arg1 = ((api.A8.TypeProjection) arg1).a();
                    arg1 = ((api.A8.TypeSubstitutor) self).p(o2, arg1);
                    oA3 = ((api.A8.TypeProjection) arg2).getType();
                    oA3 = ((api.A8.KotlinType$G) oA3).M0();
                    arg1 = api.A8.TypeWithEnhancement$v0.d(oA3, arg1);
                    oA3 = api.A8.TypeProjectionImpl.$allocate();
                    arg2 = ((api.A8.TypeProjection) arg2).a();
                    ((api.A8.TypeProjectionImpl) oA3).$init(arg2, arg1);
                    return oA3;
                case 8:
                    i3 = api.A8.w.a(o2);
                    if (i3 != 0) { block = 43; continue; }
                case 9:
                    o3 = ((api.A8.KotlinType$G) o2).M0();
                    i3 = (o3 instanceof api.A8.RawType ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 43; continue;
                case 11:
                    o3 = ((api.A8.TypeSubstitutor) self).a;
                    o3 = ((api.A8.TypeSubstitution$o0) o3).e(o2);
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o3 = api.A8.TypeSubstitutor.l(o2, o3, arg2, arg1);
                    block = 14; continue;
                case 13:
                    i3 = 0;
                    o3 = null;
                case 14:
                    o4 = ((api.A8.TypeProjection) arg1).a();
                    if (o3 != null) { block = 21; continue; }
                case 15:
                    i5 = api.A8.D.b(o2);
                    if (i5 == 0) { block = 21; continue; }
                case 16:
                    i5 = api.A8.TypeCapabilities$f0.b(o2);
                    if (i5 != 0) { block = 21; continue; }
                case 17:
                    o0 = api.A8.D.a(o2);
                    o2 = api.A8.TypeProjectionImpl.$allocate();
                    o3 = ((api.A8.KotlinType$A) o0).R0();
                    ((api.A8.TypeProjectionImpl) o2).$init(o4, o3);
                    arg3 = arg3 + i1;
                    o1 = ((api.A8.TypeSubstitutor) self).u(o2, arg2, arg3);
                    o2 = api.A8.TypeProjectionImpl.$allocate();
                    o3 = ((api.A8.KotlinType$A) o0).S0();
                    ((api.A8.TypeProjectionImpl) o2).$init(o4, o3);
                    arg2 = ((api.A8.TypeSubstitutor) self).u(o2, arg2, arg3);
                    oA3 = ((api.A8.TypeProjection) o1).a();
                    o2 = ((api.A8.TypeProjection) o1).getType();
                    o3 = ((api.A8.KotlinType$A) o0).R0();
                    if (o2 != o3) { block = 20; continue; }
                case 18:
                    o2 = ((api.A8.TypeProjection) arg2).getType();
                    o0 = ((api.A8.KotlinType$A) o0).S0();
                    if (o2 != o0) { block = 20; continue; }
                case 19:
                    return arg1;
                case 20:
                    arg1 = ((api.A8.TypeProjection) o1).getType();
                    arg1 = api.A8.TypeSubstitution$p0.a(arg1);
                    arg2 = ((api.A8.TypeProjection) arg2).getType();
                    arg2 = api.A8.TypeSubstitution$p0.a(arg2);
                    arg1 = api.A8.KotlinTypeFactory$H.d(arg1, arg2);
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) arg2).$init(oA3, arg1);
                    return arg2;
                case 21:
                    iA2 = api.G7.KotlinBuiltIns.n0(o2);
                    if (iA2 != 0) { block = 43; continue; }
                case 22:
                    iA2 = api.A8.KotlinType$I.a(o2);
                    if (iA2 == 0) { block = 24; continue; }
                case 23:
                    block = 43; continue;
                case 24:
                    if (o3 == null) { block = 41; continue; }
                case 25:
                    arg1 = ((api.A8.TypeProjection) o3).a();
                    arg1 = api.A8.TypeSubstitutor.e(o4, arg1);
                    iA2 = api.n8.CapturedTypeConstructor$d.d(o2);
                    if (iA2 != 0) { block = 31; continue; }
                case 26:
                    arg2 = api.A8.TypeSubstitutor$b.a;
                    arg3 = ((api.java.lang.Enum) arg1).ordinal();
                    iA2 = ((int[]) arg2)[arg3];
                    if (iA2 == i1) { block = 30; continue; }
                case 27:
                    if (iA2 == i0) { block = 29; continue; }
                case 28:
                    block = 31; continue;
                case 29:
                    arg1 = api.A8.TypeProjectionImpl.$allocate();
                    arg2 = api.A8.Variance.OUT_VARIANCE;
                    oA3 = ((api.A8.KotlinType$G) o2).J0();
                    oA3 = ((api.A8.TypeConstructor) oA3).o();
                    oA3 = ((api.G7.KotlinBuiltIns) oA3).I();
                    ((api.A8.TypeProjectionImpl) arg1).$init(arg2, oA3);
                    return arg1;
                case 30:
                    arg1 = api.A8.TypeSubstitutor$c.$allocate();
                    arg2 = "Out-projection in in-position";
                    ((api.A8.TypeSubstitutor$c) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 31:
                    arg2 = api.A8.TypeCapabilities$f0.a(o2);
                    arg3 = ((api.A8.TypeProjection) o3).b();
                    if (arg3 == 0) { block = 33; continue; }
                case 32:
                    return o3;
                case 33:
                    if (arg2 == null) { block = 35; continue; }
                case 34:
                    oA3 = ((api.A8.TypeProjection) o3).getType();
                    arg2 = ((api.A8.TypeCapabilities$n) arg2).A0(oA3);
                    block = 36; continue;
                case 35:
                    arg2 = ((api.A8.TypeProjection) o3).getType();
                    arg3 = ((api.A8.KotlinType$G) o2).K0();
                    arg2 = api.A8.TypeUtils.q(arg2, arg3);
                case 36:
                    oA3 = ((api.A8.KotlinType$G) o2).getAnnotations();
                    arg3 = ((api.K7.Annotations$g) oA3).isEmpty();
                    if (arg3 != 0) { block = 38; continue; }
                case 37:
                    oA3 = ((api.A8.TypeSubstitutor) self).a;
                    o2 = ((api.A8.KotlinType$G) o2).getAnnotations();
                    oA3 = ((api.A8.TypeSubstitution$o0) oA3).d(o2);
                    oA3 = api.A8.TypeSubstitutor.i(oA3);
                    o2 = api.K7.Annotations$k.$allocate();
                    o5 = ((api.A8.KotlinType$G) arg2).getAnnotations();
                    o0 = new api.K7.Annotations$g[i0];
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o0)[i6] = o5;
                    ((Object[]) o0)[i1] = oA3;
                    ((api.K7.Annotations$k) o2).$init(o0);
                    arg2 = api.F8.TypeUtils.x(arg2, o2);
                case 38:
                    oA3 = api.A8.TypeSubstitutor$d.NO_CONFLICT;
                    if (arg1 != oA3) { block = 40; continue; }
                case 39:
                    arg1 = ((api.A8.TypeProjection) o3).a();
                    o4 = api.A8.TypeSubstitutor.d(o4, arg1);
                case 40:
                    arg1 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) arg1).$init(o4, arg2);
                    return arg1;
                case 41:
                    arg1 = ((api.A8.TypeSubstitutor) self).r(arg1, arg3);
                    if (arg1 != null) { block = 43; continue; }
                case 42:
                    iA2 = 25;
                    api.A8.TypeSubstitutor.a(iA2);
                case 43:
                    return arg1;
            }
        }
    }
}
