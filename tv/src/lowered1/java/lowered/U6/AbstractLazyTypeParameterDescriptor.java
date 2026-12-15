package lowered.U6;

/** AbstractLazyTypeParameterDescriptor.java (U6.b) */
public final class AbstractLazyTypeParameterDescriptor {

    /** <init>(LH7/n;LR6/m;LS6/g;Lq7/f;LI7/x0;ZILR6/b0;LR6/e0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, Object arg9) throws Throwable {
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
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 10:
                    if (arg8 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 12:
                    if (arg9 != null) { block = 14; continue; }
                case 13:
                    i0 = 6;
                    api.U6.AbstractLazyTypeParameterDescriptor.E(i0);
                case 14:
                    ((api.U6.AbstractTypeParameterDescriptor) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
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
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    oA0 = "storageManager";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 2:
                    oA0 = "supertypeLoopChecker";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 3:
                    oA0 = "source";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 4:
                    oA0 = "variance";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 5:
                    oA0 = "name";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 6:
                    oA0 = "annotations";
                    ((Object[]) o0)[i1] = oA0;
                    block = 8; continue;
                case 7:
                    oA0 = "containingDeclaration";
                    ((Object[]) o0)[i1] = oA0;
                case 8:
                    arg1 = 1;
                    o1 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
                    ((Object[]) o0)[arg1] = o1;
                    arg1 = 2;
                    o1 = "<init>";
                    ((Object[]) o0)[arg1] = o1;
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U6.AbstractTypeParameterDescriptor) self).B();
                    o1 = "";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "reified ";
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.U6.AbstractTypeParameterDescriptor) self).m();
                    o3 = api.I7.Variance.INVARIANT;
                    if (o2 != o3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.U6.AbstractTypeParameterDescriptor) self).m();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 6:
                    o2 = ((api.U6.DeclarationDescriptorImpl) self).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o1 = "%s%s%s";
                    o0 = api.java.lang.String.format(o1, o0);
                    return o0;
            }
        }
    }
}
