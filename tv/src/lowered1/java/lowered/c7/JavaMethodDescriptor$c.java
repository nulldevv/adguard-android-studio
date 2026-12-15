package lowered.c7;

/** JavaMethodDescriptor.java (c7.e$c) */
public final class JavaMethodDescriptor$c {
    /** [Lc7/e$c; */
    public static Object[] $VALUES;
    /** Lc7/e$c; */
    public static Object NON_STABLE_DECLARED;
    /** Lc7/e$c; */
    public static Object NON_STABLE_SYNTHESIZED;
    /** Lc7/e$c; */
    public static Object STABLE_DECLARED;
    /** Lc7/e$c; */
    public static Object STABLE_SYNTHESIZED;
    public boolean isStable;
    public boolean isSynthesized;

    /** $$$reportNull$$$0(I)V */
    public static void $$$reportNull$$$0(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus";
        o0 = "get";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "@NotNull method %s.%s must not return null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        o0 = api.c7.JavaMethodDescriptor$c.$allocate();
        o1 = "NON_STABLE_DECLARED";
        i2 = 0;
        o2 = null;
        ((api.c7.JavaMethodDescriptor$c) o0).$init(o1, i2, i2, i2);
        api.c7.JavaMethodDescriptor$c.NON_STABLE_DECLARED = o0;
        o1 = api.c7.JavaMethodDescriptor$c.$allocate();
        o3 = "STABLE_DECLARED";
        i4 = 1;
        ((api.c7.JavaMethodDescriptor$c) o1).$init(o3, i4, i4, i2);
        api.c7.JavaMethodDescriptor$c.STABLE_DECLARED = o1;
        o3 = api.c7.JavaMethodDescriptor$c.$allocate();
        o5 = "NON_STABLE_SYNTHESIZED";
        i6 = 2;
        ((api.c7.JavaMethodDescriptor$c) o3).$init(o5, i6, i2, i4);
        api.c7.JavaMethodDescriptor$c.NON_STABLE_SYNTHESIZED = o3;
        o2 = api.c7.JavaMethodDescriptor$c.$allocate();
        o5 = "STABLE_SYNTHESIZED";
        i6 = 3;
        ((api.c7.JavaMethodDescriptor$c) o2).$init(o5, i6, i4, i4);
        api.c7.JavaMethodDescriptor$c.STABLE_SYNTHESIZED = o2;
        o0 = new api.c7.JavaMethodDescriptor$c[] {(api.c7.JavaMethodDescriptor$c) o0, (api.c7.JavaMethodDescriptor$c) o1, (api.c7.JavaMethodDescriptor$c) o3, (api.c7.JavaMethodDescriptor$c) o2};
        api.c7.JavaMethodDescriptor$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.c7.JavaMethodDescriptor$c) self).isStable = arg3;
        ((api.c7.JavaMethodDescriptor$c) self).isSynthesized = arg4;
        return;
    }

    /** get(ZZ)Lc7/e$c; */
    public static Object get(int arg1, int arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA0 = api.c7.JavaMethodDescriptor$c.STABLE_SYNTHESIZED;
                    block = 7; continue;
                case 3:
                    oA0 = api.c7.JavaMethodDescriptor$c.STABLE_DECLARED;
                    block = 7; continue;
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA0 = api.c7.JavaMethodDescriptor$c.NON_STABLE_SYNTHESIZED;
                    block = 7; continue;
                case 6:
                    oA0 = api.c7.JavaMethodDescriptor$c.NON_STABLE_DECLARED;
                case 7:
                    if (oA0 != null) { block = 9; continue; }
                case 8:
                    arg2 = 0;
                    oA1 = null;
                    api.c7.JavaMethodDescriptor$c.$$$reportNull$$$0(arg2);
                case 9:
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lc7/e$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c7.JavaMethodDescriptor$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.c7.JavaMethodDescriptor$c.class);
        return arg1;
    }

    /** values()[Lc7/e$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.c7.JavaMethodDescriptor$c.$VALUES;
        o0 = ((api.arrays.api_c7_e$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.c7.JavaMethodDescriptor$c[].class);
        return o0;
    }
}
