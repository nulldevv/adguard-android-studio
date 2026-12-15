package lowered.B8;

/** TypeCheckerProcedureCallbacksImpl.java (B8.t) */
public final class TypeCheckerProcedureCallbacksImpl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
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
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 1; continue;
                        case 4: block = 7; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 6; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                    }
                case 1:
                    o2 = "a";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 2:
                    o2 = "typeProjection";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 3:
                    o2 = "type";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 4:
                    o2 = "supertype";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 5:
                    o2 = "subtype";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 6:
                    o2 = "typeCheckingProcedure";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 7:
                    o2 = "b";
                    ((Object[]) o0)[i1] = o2;
                case 8:
                    i1 = 1;
                    o2 = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 2;
                    switch (arg1) {
                        case 3: block = 13; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 12; continue;
                        case 7: block = 12; continue;
                        case 8: block = 11; continue;
                        case 9: block = 11; continue;
                        case 10: block = 10; continue;
                        case 11: block = 10; continue;
                    }
                case 9:
                    oA0 = "assertEqualTypes";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 10:
                    oA0 = "noCorrespondingSupertype";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 11:
                    oA0 = "capture";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 12:
                    oA0 = "assertSubtype";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 13:
                    oA0 = "assertEqualTypeConstructors";
                    ((Object[]) o0)[i1] = oA0;
                case 14:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** a(LA8/h0;LA8/h0;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.B8.TypeCheckerProcedureCallbacksImpl.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.B8.TypeCheckerProcedureCallbacksImpl.b(i0);
                case 4:
                    iA1 = ((api.java.lang.Object) arg1).$equals(arg2);
                    return iA1;
            }
        }
    }
}
