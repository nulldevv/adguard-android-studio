package lowered.O6;

/** KotlinBuiltIns.java (O6.h$e) */
public final class KotlinBuiltIns$e {
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;

    /** <init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                    api.O6.KotlinBuiltIns$e.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.O6.KotlinBuiltIns$e.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.O6.KotlinBuiltIns$e.a(i0);
                case 6:
                    ((api.java.lang.Object) self).$init();
                    ((api.O6.KotlinBuiltIns$e) self).a = arg1;
                    ((api.O6.KotlinBuiltIns$e) self).b = arg2;
                    ((api.O6.KotlinBuiltIns$e) self).c = arg3;
                    return;
            }
        }
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LO6/h$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.O6.KotlinBuiltIns$e) self).$init(arg1, arg2, arg3);
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o3 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (arg1 == i2) { block = 4; continue; }
                case 1:
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    oA0 = "primitiveTypeToArrayKotlinType";
                    ((Object[]) o0)[i3] = oA0;
                    block = 5; continue;
                case 3:
                    oA0 = "kotlinArrayTypeToPrimitiveKotlinType";
                    ((Object[]) o0)[i3] = oA0;
                    block = 5; continue;
                case 4:
                    oA0 = "primitiveKotlinTypeToKotlinArrayType";
                    ((Object[]) o0)[i3] = oA0;
                case 5:
                    oA0 = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
                    ((Object[]) o0)[i2] = oA0;
                    oA0 = "<init>";
                    ((Object[]) o0)[i1] = oA0;
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }
}
