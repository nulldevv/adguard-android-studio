package lowered.K8;

/** WrappedValues.java (K8.h$b) */
public final class WrappedValues$b {
    /** Ljava/lang/Throwable; */
    public Object a;

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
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
                    api.K8.WrappedValues$b.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.K8.WrappedValues$b) self).a = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Throwable;LK8/h$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.K8.WrappedValues$b) self).$init(arg1);
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = 3;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
                    i5 = 0;
                    o5 = null;
                    if (arg1 == i0) { block = 8; continue; }
                case 7:
                    o6 = "throwable";
                    ((Object[]) o3)[i5] = o6;
                    block = 9; continue;
                case 8:
                    ((Object[]) o3)[i5] = o4;
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    ((Object[]) o3)[i0] = o4;
                    block = 12; continue;
                case 11:
                    o4 = "getThrowable";
                    ((Object[]) o3)[i0] = o4;
                case 12:
                    if (arg1 == i0) { block = 14; continue; }
                case 13:
                    o4 = "<init>";
                    ((Object[]) o3)[i2] = o4;
                case 14:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 17; continue;
                case 16:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 17:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()Ljava/lang/Throwable; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K8.WrappedValues$b) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.K8.WrappedValues$b.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K8.WrappedValues$b) self).a;
        o0 = ((api.java.lang.Throwable) o0).$toString();
        return o0;
    }
}
