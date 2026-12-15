package lowered.A8;

/** TypeUtils.java (A8.t0) */
public final class TypeUtils {
    /** LA8/O; */
    public static Object a;
    /** LA8/O; */
    public static Object b;
    /** LA8/O; */
    public static Object c;
    /** LA8/O; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.C8.ErrorTypeKind.DONT_CARE;
        i1 = 0;
        o1 = null;
        o2 = new api.java.lang.String[i1];
        o0 = api.C8.ErrorUtils.d(o0, o2);
        api.A8.TypeUtils.a = o0;
        o0 = api.C8.ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE;
        o1 = new api.java.lang.String[i1];
        o0 = api.C8.ErrorUtils.d(o0, o1);
        api.A8.TypeUtils.b = o0;
        o0 = api.A8.TypeUtils$a.$allocate();
        o1 = "NO_EXPECTED_TYPE";
        ((api.A8.TypeUtils$a) o0).$init(o1);
        api.A8.TypeUtils.c = o0;
        o0 = api.A8.TypeUtils$a.$allocate();
        o1 = "UNIT_EXPECTED_TYPE";
        ((api.A8.TypeUtils$a) o0).$init(o1);
        api.A8.TypeUtils.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i17 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 7;
                    i2 = 6;
                    i3 = 53;
                    i4 = 48;
                    i5 = 35;
                    i6 = 26;
                    i7 = 19;
                    i8 = 17;
                    i9 = 15;
                    i10 = 11;
                    i11 = 9;
                    i12 = 4;
                    if (i0 == i12) { block = 14; continue; }
                case 1:
                    if (i0 == i11) { block = 14; continue; }
                case 2:
                    if (i0 == i10) { block = 14; continue; }
                case 3:
                    if (i0 == i9) { block = 14; continue; }
                case 4:
                    if (i0 == i8) { block = 14; continue; }
                case 5:
                    if (i0 == i7) { block = 14; continue; }
                case 6:
                    if (i0 == i6) { block = 14; continue; }
                case 7:
                    if (i0 == i5) { block = 14; continue; }
                case 8:
                    if (i0 == i4) { block = 14; continue; }
                case 9:
                    if (i0 == i3) { block = 14; continue; }
                case 10:
                    if (i0 == i2) { block = 14; continue; }
                case 11:
                    if (i0 == i1) { block = 14; continue; }
                case 12:
                    switch (i0) {
                        case 56: block = 14; continue;
                        case 57: block = 14; continue;
                        case 58: block = 14; continue;
                        case 59: block = 14; continue;
                    }
                case 13:
                    o13 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 15; continue;
                case 14:
                    o13 = "@NotNull method %s.%s must not return null";
                case 15:
                    i14 = 2;
                    if (i0 == i12) { block = 29; continue; }
                case 16:
                    if (i0 == i11) { block = 29; continue; }
                case 17:
                    if (i0 == i10) { block = 29; continue; }
                case 18:
                    if (i0 == i9) { block = 29; continue; }
                case 19:
                    if (i0 == i8) { block = 29; continue; }
                case 20:
                    if (i0 == i7) { block = 29; continue; }
                case 21:
                    if (i0 == i6) { block = 29; continue; }
                case 22:
                    if (i0 == i5) { block = 29; continue; }
                case 23:
                    if (i0 == i4) { block = 29; continue; }
                case 24:
                    if (i0 == i3) { block = 29; continue; }
                case 25:
                    if (i0 == i2) { block = 29; continue; }
                case 26:
                    if (i0 == i1) { block = 29; continue; }
                case 27:
                    switch (i0) {
                        case 56: block = 29; continue;
                        case 57: block = 29; continue;
                        case 58: block = 29; continue;
                        case 59: block = 29; continue;
                    }
                case 28:
                    i15 = 3;
                    block = 30; continue;
                case 29:
                    i15 = i14;
                case 30:
                    o15 = new api.java.lang.Object[i15];
                    o16 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                    i17 = 0;
                    o17 = null;
                    switch (i0) {
                        case 4: block = 54; continue;
                        case 5: block = 31; continue;
                        case 6: block = 54; continue;
                        case 7: block = 54; continue;
                        case 8: block = 31; continue;
                        case 9: block = 54; continue;
                        case 10: block = 31; continue;
                        case 11: block = 54; continue;
                        case 12: block = 53; continue;
                        case 13: block = 52; continue;
                        case 14: block = 51; continue;
                        case 15: block = 54; continue;
                        case 16: block = 50; continue;
                        case 17: block = 54; continue;
                        case 18: block = 31; continue;
                        case 19: block = 54; continue;
                        case 20: block = 49; continue;
                        case 21: block = 48; continue;
                        case 22: block = 47; continue;
                        case 23: block = 31; continue;
                        case 24: block = 46; continue;
                        case 25: block = 31; continue;
                        case 26: block = 54; continue;
                        case 27: block = 31; continue;
                        case 28: block = 31; continue;
                        case 29: block = 31; continue;
                        case 30: block = 31; continue;
                        case 31: block = 45; continue;
                        case 32: block = 44; continue;
                        case 33: block = 45; continue;
                        case 34: block = 43; continue;
                        case 35: block = 54; continue;
                        case 36: block = 42; continue;
                        case 37: block = 41; continue;
                        case 38: block = 31; continue;
                        case 39: block = 40; continue;
                        case 40: block = 31; continue;
                        case 41: block = 39; continue;
                        case 42: block = 38; continue;
                        case 43: block = 37; continue;
                        case 44: block = 37; continue;
                        case 45: block = 36; continue;
                        case 46: block = 36; continue;
                        case 47: block = 35; continue;
                        case 48: block = 54; continue;
                        case 49: block = 34; continue;
                        case 50: block = 34; continue;
                        case 51: block = 35; continue;
                        case 52: block = 33; continue;
                        case 53: block = 54; continue;
                        case 54: block = 32; continue;
                        case 55: block = 33; continue;
                        case 56: block = 54; continue;
                        case 57: block = 54; continue;
                        case 58: block = 54; continue;
                        case 59: block = 54; continue;
                    }
                case 31:
                    o18 = "type";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 32:
                    o18 = "literalTypeConstructor";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 33:
                    o18 = "expectedType";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 34:
                    o18 = "supertypes";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 35:
                    o18 = "numberValueTypeConstructor";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 36:
                    o18 = "parameterDescriptor";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 37:
                    o18 = "isSpecialType";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 38:
                    o18 = "specialType";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 39:
                    o18 = "typeParameterConstructors";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 40:
                    o18 = "typeParameters";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 41:
                    o18 = "b";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 42:
                    o18 = "a";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 43:
                    o18 = "projections";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 44:
                    o18 = "typeArguments";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 45:
                    o18 = "clazz";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 46:
                    o18 = "result";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 47:
                    o18 = "substitutor";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 48:
                    o18 = "superType";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 49:
                    o18 = "subType";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 50:
                    o18 = "parameters";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 51:
                    o18 = "refinedTypeFactory";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 52:
                    o18 = "unsubstitutedMemberScope";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 53:
                    o18 = "typeConstructor";
                    ((Object[]) o15)[i17] = o18;
                    block = 55; continue;
                case 54:
                    ((Object[]) o15)[i17] = o16;
                case 55:
                    o17 = "getDefaultTypeProjections";
                    o18 = "getImmediateSupertypes";
                    o19 = "getAllSupertypes";
                    o20 = "substituteProjectionsForParameters";
                    o21 = "getDefaultPrimitiveNumberType";
                    o22 = "getPrimitiveNumberType";
                    i23 = 1;
                    if (i0 == i12) { block = 77; continue; }
                case 56:
                    if (i0 == i11) { block = 76; continue; }
                case 57:
                    if (i0 == i10) { block = 75; continue; }
                case 58:
                    if (i0 == i9) { block = 75; continue; }
                case 59:
                    if (i0 == i8) { block = 74; continue; }
                case 60:
                    if (i0 == i7) { block = 73; continue; }
                case 61:
                    if (i0 == i6) { block = 72; continue; }
                case 62:
                    if (i0 == i5) { block = 71; continue; }
                case 63:
                    if (i0 == i4) { block = 70; continue; }
                case 64:
                    if (i0 == i3) { block = 69; continue; }
                case 65:
                    if (i0 == i2) { block = 76; continue; }
                case 66:
                    if (i0 == i1) { block = 76; continue; }
                case 67:
                    switch (i0) {
                        case 56: block = 69; continue;
                        case 57: block = 69; continue;
                        case 58: block = 69; continue;
                        case 59: block = 69; continue;
                    }
                case 68:
                    ((Object[]) o15)[i23] = o16;
                    block = 78; continue;
                case 69:
                    ((Object[]) o15)[i23] = o22;
                    block = 78; continue;
                case 70:
                    ((Object[]) o15)[i23] = o21;
                    block = 78; continue;
                case 71:
                    ((Object[]) o15)[i23] = o20;
                    block = 78; continue;
                case 72:
                    ((Object[]) o15)[i23] = o19;
                    block = 78; continue;
                case 73:
                    ((Object[]) o15)[i23] = o18;
                    block = 78; continue;
                case 74:
                    ((Object[]) o15)[i23] = o17;
                    block = 78; continue;
                case 75:
                    o16 = "makeUnsubstitutedType";
                    ((Object[]) o15)[i23] = o16;
                    block = 78; continue;
                case 76:
                    o16 = "makeNullableIfNeeded";
                    ((Object[]) o15)[i23] = o16;
                    block = 78; continue;
                case 77:
                    o16 = "makeNullableAsSpecified";
                    ((Object[]) o15)[i23] = o16;
                case 78:
                    switch (i0) {
                        case 1: block = 108; continue;
                        case 2: block = 107; continue;
                        case 3: block = 106; continue;
                        case 4: block = 109; continue;
                        case 5: block = 105; continue;
                        case 6: block = 109; continue;
                        case 7: block = 109; continue;
                        case 8: block = 105; continue;
                        case 9: block = 109; continue;
                        case 10: block = 104; continue;
                        case 11: block = 109; continue;
                        case 12: block = 103; continue;
                        case 13: block = 103; continue;
                        case 14: block = 103; continue;
                        case 15: block = 109; continue;
                        case 16: block = 102; continue;
                        case 17: block = 109; continue;
                        case 18: block = 101; continue;
                        case 19: block = 109; continue;
                        case 20: block = 100; continue;
                        case 21: block = 100; continue;
                        case 22: block = 100; continue;
                        case 23: block = 99; continue;
                        case 24: block = 99; continue;
                        case 25: block = 98; continue;
                        case 26: block = 109; continue;
                        case 27: block = 97; continue;
                        case 28: block = 96; continue;
                        case 29: block = 95; continue;
                        case 30: block = 94; continue;
                        case 31: block = 93; continue;
                        case 32: block = 93; continue;
                        case 33: block = 92; continue;
                        case 34: block = 92; continue;
                        case 35: block = 109; continue;
                        case 36: block = 91; continue;
                        case 37: block = 91; continue;
                        case 38: block = 90; continue;
                        case 39: block = 90; continue;
                        case 40: block = 89; continue;
                        case 41: block = 89; continue;
                        case 42: block = 88; continue;
                        case 43: block = 88; continue;
                        case 44: block = 88; continue;
                        case 45: block = 87; continue;
                        case 46: block = 87; continue;
                        case 47: block = 86; continue;
                        case 48: block = 109; continue;
                        case 49: block = 86; continue;
                        case 50: block = 85; continue;
                        case 51: block = 84; continue;
                        case 52: block = 84; continue;
                        case 53: block = 109; continue;
                        case 54: block = 84; continue;
                        case 55: block = 84; continue;
                        case 56: block = 109; continue;
                        case 57: block = 109; continue;
                        case 58: block = 109; continue;
                        case 59: block = 109; continue;
                        case 60: block = 83; continue;
                        case 61: block = 82; continue;
                        case 62: block = 81; continue;
                        case 63: block = 80; continue;
                    }
                case 79:
                    o16 = "noExpectedType";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 80:
                    o16 = "getTypeParameterDescriptorOrNull";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 81:
                    o16 = "isNonReifiedTypeParameter";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 82:
                    o16 = "isReifiedTypeParameter";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 83:
                    o16 = "isTypeParameter";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 84:
                    ((Object[]) o15)[i14] = o22;
                    block = 109; continue;
                case 85:
                    o16 = "findByFqName";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 86:
                    ((Object[]) o15)[i14] = o21;
                    block = 109; continue;
                case 87:
                    o16 = "makeStarProjection";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 88:
                    o16 = "contains";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 89:
                    o16 = "dependsOnTypeConstructors";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 90:
                    o16 = "dependsOnTypeParameters";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 91:
                    o16 = "equalTypes";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 92:
                    ((Object[]) o15)[i14] = o20;
                    block = 109; continue;
                case 93:
                    o16 = "substituteParameters";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 94:
                    o16 = "getClassDescriptor";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 95:
                    o16 = "hasNullableSuperType";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 96:
                    o16 = "acceptsNullable";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 97:
                    o16 = "isNullableType";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 98:
                    ((Object[]) o15)[i14] = o19;
                    block = 109; continue;
                case 99:
                    o16 = "collectAllSupertypes";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 100:
                    o16 = "createSubstitutedSupertype";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 101:
                    ((Object[]) o15)[i14] = o18;
                    block = 109; continue;
                case 102:
                    ((Object[]) o15)[i14] = o17;
                    block = 109; continue;
                case 103:
                    o16 = "makeUnsubstitutedType";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 104:
                    o16 = "canHaveSubtypes";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 105:
                    o16 = "makeNullableIfNeeded";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 106:
                    o16 = "makeNullableAsSpecified";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 107:
                    o16 = "makeNotNullable";
                    ((Object[]) o15)[i14] = o16;
                    block = 109; continue;
                case 108:
                    o16 = "makeNullable";
                    ((Object[]) o15)[i14] = o16;
                case 109:
                    o13 = api.java.lang.String.format(o13, o15);
                    if (i0 == i12) { block = 123; continue; }
                case 110:
                    if (i0 == i11) { block = 123; continue; }
                case 111:
                    if (i0 == i10) { block = 123; continue; }
                case 112:
                    if (i0 == i9) { block = 123; continue; }
                case 113:
                    if (i0 == i8) { block = 123; continue; }
                case 114:
                    if (i0 == i7) { block = 123; continue; }
                case 115:
                    if (i0 == i6) { block = 123; continue; }
                case 116:
                    if (i0 == i5) { block = 123; continue; }
                case 117:
                    if (i0 == i4) { block = 123; continue; }
                case 118:
                    if (i0 == i3) { block = 123; continue; }
                case 119:
                    if (i0 == i2) { block = 123; continue; }
                case 120:
                    if (i0 == i1) { block = 123; continue; }
                case 121:
                    switch (i0) {
                        case 56: block = 123; continue;
                        case 57: block = 123; continue;
                        case 58: block = 123; continue;
                        case 59: block = 123; continue;
                    }
                case 122:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o13);
                    block = 124; continue;
                case 123:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(o13);
                case 124:
                    throw (Throwable) o0;
            }
        }
    }

    /** b(LA8/G;)Z */
    public static int b(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 28;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    i0 = ((api.A8.KotlinType$G) arg1).K0();
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = api.A8.D.b(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = api.A8.D.a(arg1);
                    arg1 = ((api.A8.KotlinType$A) arg1).S0();
                    iA0 = api.A8.TypeUtils.b(arg1);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** c(LA8/G;Lkotlin/jvm/functions/Function1;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 43;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    iA0 = api.A8.TypeUtils.d(arg1, arg2, o0);
                    return iA0;
            }
        }
    }

    /** d(LA8/G;Lkotlin/jvm/functions/Function1;LK8/g;)Z */
    public static int d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 44;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.A8.KotlinType$G) arg1).M0();
                    i2 = api.A8.TypeUtils.w(arg1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA0;
                case 6:
                    if (arg3 == null) { block = 9; continue; }
                case 7:
                    i2 = ((api.K8.SmartSet) arg3).contains(arg1);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    i3 = 1;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    arg3 = api.K8.SmartSet.a();
                case 13:
                    ((api.K8.SmartSet) arg3).add(arg1);
                    i2 = (o1 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$A.class);
                    block = 16; continue;
                case 15:
                    i2 = 0;
                    o2 = null;
                case 16:
                    if (o2 == null) { block = 20; continue; }
                case 17:
                    o4 = ((api.A8.KotlinType$A) o2).R0();
                    i4 = api.A8.TypeUtils.d(o4, arg2, arg3);
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.A8.KotlinType$A) o2).S0();
                    i2 = api.A8.TypeUtils.d(o2, arg2, arg3);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    return i3;
                case 20:
                    i2 = (o1 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    o1 = bridge.Runtime.cast(o1, api.A8.SpecialTypes$p.class);
                    o1 = ((api.A8.SpecialTypes$p) o1).V0();
                    i1 = api.A8.TypeUtils.d(o1, arg2, arg3);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    return i3;
                case 23:
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    i2 = (o1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i2 == 0) { block = 29; continue; }
                case 24:
                    o1 = bridge.Runtime.cast(o1, api.A8.IntersectionTypeConstructor.class);
                    arg1 = ((api.A8.IntersectionTypeConstructor) o1).p();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 25:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 28; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    i1 = api.A8.TypeUtils.d(o1, arg2, arg3);
                    if (i1 == 0) { block = 25; continue; }
                case 27:
                    return i3;
                case 28:
                    return i0;
                case 29:
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 30:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.TypeProjection.class);
                    i2 = ((api.A8.TypeProjection) o1).b();
                    if (i2 == 0) { block = 33; continue; }
                case 32:
                    block = 30; continue;
                case 33:
                    o1 = ((api.A8.TypeProjection) o1).getType();
                    i1 = api.A8.TypeUtils.d(o1, arg2, arg3);
                    if (i1 == 0) { block = 30; continue; }
                case 34:
                    return i3;
                case 35:
                    return i0;
            }
        }
    }

    /** e(LA8/G;LA8/G;LA8/q0;)LA8/G; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 20;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 21;
                    api.A8.TypeUtils.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 22;
                    api.A8.TypeUtils.a(i0);
                case 6:
                    o0 = api.A8.Variance.INVARIANT;
                    arg2 = ((api.A8.TypeSubstitutor) arg3).p(arg2, o0);
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    iA0 = ((api.A8.KotlinType$G) arg1).K0();
                    arg1 = api.A8.TypeUtils.q(arg2, iA0);
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(LA8/G;)LJ7/e; */
    public static Object f(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 30;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** g(Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeParameterDescriptor.class);
                    o2 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = ((api.J7.ClassifierDescriptor) o1).r();
                    ((api.A8.TypeProjectionImpl) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 3; continue;
                case 5:
                    arg1 = api.f7.q.Z0(o0);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    i0 = 17;
                    api.A8.TypeUtils.a(i0);
                case 7:
                    return arg1;
            }
        }
    }

    /** h(LA8/G;)Ljava/util/List; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 18;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = api.A8.TypeSubstitutor.f(arg1);
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    o1 = ((api.A8.TypeConstructor) o1).p();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Collection) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
                    o3 = api.A8.TypeUtils.e(arg1, o3, o0);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o2).add(o3);
                    block = 3; continue;
                case 6:
                    return o2;
            }
        }
    }

    /** i(LA8/G;)LJ7/g0; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 63;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i0 = (o0 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeParameterDescriptor.class);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j(LA8/G;)Z */
    public static int j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 29;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i0 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.A8.TypeUtils.h(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    i0 = api.A8.TypeUtils.l(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 7:
                    iA0 = 1;
                    return iA0;
                case 8:
                    return i1;
            }
        }
    }

    /** k(LA8/G;)Z */
    public static int k(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = api.A8.TypeUtils.a;
                    o0 = ((api.A8.KotlinType$G) o0).J0();
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** l(LA8/G;)Z */
    public static int l(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 27;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    i0 = ((api.A8.KotlinType$G) arg1).K0();
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = api.A8.D.b(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = api.A8.D.a(arg1);
                    o0 = ((api.A8.KotlinType$A) o0).S0();
                    i0 = api.A8.TypeUtils.l(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i0 = api.A8.SpecialTypes$T.c(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    i0 = api.A8.TypeUtils.m(arg1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    iA0 = api.A8.TypeUtils.j(arg1);
                    return iA0;
                case 11:
                    i0 = (arg1 instanceof api.A8.StubTypes$e ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.StubTypes$e.class);
                    arg1 = ((api.A8.StubTypes$e) arg1).S0();
                    arg1 = ((api.B8.n) arg1).a();
                    if (arg1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).r();
                    iA0 = api.A8.TypeUtils.j(arg1);
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = i2;
                case 16:
                    return i1;
                case 17:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    i0 = (arg1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 18:
                    arg1 = ((api.A8.TypeConstructor) arg1).p();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 19:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    i0 = api.A8.TypeUtils.l(o0);
                    if (i0 == 0) { block = 19; continue; }
                case 21:
                    return i1;
                case 22:
                    return i2;
            }
        }
    }

    /** m(LA8/G;)Z */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 60;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = api.A8.TypeUtils.i(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    iA0 = (arg1 instanceof api.B8.n ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** n(LA8/G;)LA8/G; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.A8.TypeUtils.p(arg1, i0);
                    return arg1;
            }
        }
    }

    /** o(LA8/G;)LA8/G; */
    public static Object o(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.A8.TypeUtils.a(i0);
                case 2:
                    arg1 = api.A8.TypeUtils.p(arg1, i0);
                    return arg1;
            }
        }
    }

    /** p(LA8/G;Z)LA8/G; */
    public static Object p(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    arg1 = ((api.A8.KotlinType$w0) arg1).N0(arg2);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg2 = 4;
                    api.A8.TypeUtils.a(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** q(LA8/G;Z)LA8/G; */
    public static Object q(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.A8.TypeUtils.o(arg1);
                    return arg1;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg2 = 9;
                    api.A8.TypeUtils.a(arg2);
                case 6:
                    return arg1;
            }
        }
    }

    /** r(LA8/O;Z)LA8/O; */
    public static Object r(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    arg2 = 1;
                    arg1 = ((api.A8.KotlinType$O) arg1).Q0(arg2);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg2 = 6;
                    api.A8.TypeUtils.a(arg2);
                case 5:
                    return arg1;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg2 = 7;
                    api.A8.TypeUtils.a(arg2);
                case 8:
                    return arg1;
            }
        }
    }

    /** s(LJ7/g0;)LA8/l0; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 45;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o0 = api.A8.StarProjectionImpl$V.$allocate();
                    ((api.A8.StarProjectionImpl$V) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** t(LJ7/g0;LA8/y;)LA8/l0; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 46;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    arg2 = ((api.A8.ErasureTypeAttributes) arg2).b();
                    o0 = api.A8.TypeUsage.SUPERTYPE;
                    if (arg2 != o0) { block = 4; continue; }
                case 3:
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = api.A8.StarProjectionImpl$W.b(arg1);
                    ((api.A8.TypeProjectionImpl) arg2).$init(arg1);
                    return arg2;
                case 4:
                    arg2 = api.A8.StarProjectionImpl$V.$allocate();
                    ((api.A8.StarProjectionImpl$V) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** u(LA8/h0;Lt8/h;Lkotlin/jvm/functions/Function1;)LA8/O; */
    public static Object u(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.A8.TypeUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.A8.TypeUtils.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 14;
                    api.A8.TypeUtils.a(i0);
                case 6:
                    o0 = ((api.A8.TypeConstructor) arg1).getParameters();
                    o3 = api.A8.TypeUtils.g(o0);
                    o0 = api.A8.TypeAttributes$d0.i;
                    o1 = ((api.A8.TypeAttributes$a) o0).i();
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    arg1 = api.A8.KotlinTypeFactory$H.l(o1, o2, o3, i4, o5, o6);
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA1 = 15;
                    api.A8.TypeUtils.a(iA1);
                case 8:
                    return arg1;
            }
        }
    }

    /** v(LJ7/h;Lt8/h;Lkotlin/jvm/functions/Function1;)LA8/O; */
    public static Object v(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.C8.ErrorUtils.m(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg2 = api.C8.ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE;
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    arg1 = api.C8.ErrorUtils.d(arg2, arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 11;
                    api.A8.TypeUtils.a(iA1);
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).h();
                    arg1 = api.A8.TypeUtils.u(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** w(LA8/G;)Z */
    public static int w(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.A8.TypeUtils.a(i0);
                case 2:
                    o1 = api.A8.TypeUtils.c;
                    if (arg1 == o1) { block = 4; continue; }
                case 3:
                    o1 = api.A8.TypeUtils.d;
                    if (arg1 != o1) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
