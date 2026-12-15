package lowered.J7;

/** TypeCheckingProcedure.java (J7.u) */
public final class TypeCheckingProcedure {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10;
                    i1 = 7;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i4 = 3;
                    block = 8; continue;
                case 7:
                    i4 = i3;
                case 8:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                    i6 = 0;
                    o6 = null;
                    switch (arg1) {
                        case 1: block = 22; continue;
                        case 2: block = 9; continue;
                        case 3: block = 22; continue;
                        case 4: block = 21; continue;
                        case 5: block = 20; continue;
                        case 6: block = 19; continue;
                        case 7: block = 18; continue;
                        case 8: block = 20; continue;
                        case 9: block = 19; continue;
                        case 10: block = 18; continue;
                        case 11: block = 17; continue;
                        case 12: block = 16; continue;
                        case 13: block = 15; continue;
                        case 14: block = 14; continue;
                        case 15: block = 13; continue;
                        case 16: block = 12; continue;
                        case 17: block = 9; continue;
                        case 18: block = 22; continue;
                        case 19: block = 9; continue;
                        case 20: block = 22; continue;
                        case 21: block = 11; continue;
                        case 22: block = 10; continue;
                        case 23: block = 20; continue;
                    }
                case 9:
                    o7 = "subtype";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 10:
                    o7 = "supertypeArgumentProjection";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 11:
                    o7 = "subtypeArgumentProjection";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 12:
                    o7 = "typeArgumentVariance";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 13:
                    o7 = "typeParameterVariance";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 14:
                    o7 = "typeArgument";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 15:
                    o7 = "typeParameter";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 16:
                    o7 = "type2";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 17:
                    o7 = "type1";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 18:
                    ((Object[]) o4)[i6] = o5;
                    block = 23; continue;
                case 19:
                    o7 = "argument";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 20:
                    o7 = "parameter";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 21:
                    o7 = "typeCheckingProcedureCallbacks";
                    ((Object[]) o4)[i6] = o7;
                    block = 23; continue;
                case 22:
                    o7 = "supertype";
                    ((Object[]) o4)[i6] = o7;
                case 23:
                    o6 = "getOutType";
                    o7 = "getInType";
                    i8 = 1;
                    if (arg1 == i1) { block = 27; continue; }
                case 24:
                    if (arg1 == i0) { block = 26; continue; }
                case 25:
                    ((Object[]) o4)[i8] = o5;
                    block = 28; continue;
                case 26:
                    ((Object[]) o4)[i8] = o7;
                    block = 28; continue;
                case 27:
                    ((Object[]) o4)[i8] = o6;
                case 28:
                    switch (arg1) {
                        case 5: block = 36; continue;
                        case 6: block = 36; continue;
                        case 7: block = 37; continue;
                        case 8: block = 35; continue;
                        case 9: block = 35; continue;
                        case 10: block = 37; continue;
                        case 11: block = 34; continue;
                        case 12: block = 34; continue;
                        case 13: block = 33; continue;
                        case 14: block = 33; continue;
                        case 15: block = 33; continue;
                        case 16: block = 33; continue;
                        case 17: block = 32; continue;
                        case 18: block = 32; continue;
                        case 19: block = 31; continue;
                        case 20: block = 31; continue;
                        case 21: block = 30; continue;
                        case 22: block = 30; continue;
                        case 23: block = 30; continue;
                    }
                case 29:
                    o5 = "findCorrespondingSupertype";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 30:
                    o5 = "capture";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 31:
                    o5 = "checkSubtypeForTheSameConstructor";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 32:
                    o5 = "isSubtypeOf";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 33:
                    o5 = "getEffectiveProjectionKind";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 34:
                    o5 = "equalTypes";
                    ((Object[]) o4)[i3] = o5;
                    block = 37; continue;
                case 35:
                    ((Object[]) o4)[i3] = o7;
                    block = 37; continue;
                case 36:
                    ((Object[]) o4)[i3] = o6;
                case 37:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 40; continue; }
                case 38:
                    if (arg1 == i0) { block = 40; continue; }
                case 39:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 41; continue;
                case 40:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 41:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(LI7/G;LI7/G;)LI7/G; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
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
                    api.J7.TypeCheckingProcedure.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.J7.TypeCheckingProcedure.a(i0);
                case 4:
                    o0 = api.J7.TypeCheckerProcedureCallbacksImpl.$allocate();
                    ((api.J7.TypeCheckerProcedureCallbacksImpl) o0).$init();
                    arg1 = api.J7.TypeCheckingProcedure.c(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** c(LI7/G;LI7/G;LJ7/v;)LI7/G; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.J7.TypeCheckingProcedure.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    api.J7.TypeCheckingProcedure.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 4;
                    api.J7.TypeCheckingProcedure.a(i0);
                case 6:
                    arg1 = api.J7.y.d(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }
}
