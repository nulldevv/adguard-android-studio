package lowered.C7;

/** TransientReceiver.java (C7.j) */
public final class TransientReceiver {

    /** <init>(LI7/G;)V */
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
                    api.C7.TransientReceiver.c(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.C7.TransientReceiver) self).$init(arg1, o0);
                    return;
            }
        }
    }

    /** <init>(LI7/G;LC7/g;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.C7.TransientReceiver.c(i0);
                case 2:
                    ((api.C7.AbstractReceiverValue) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    if (arg1 == i2) { block = 2; continue; }
                case 1:
                    o3 = "type";
                    ((Object[]) o0)[i1] = o3;
                    block = 3; continue;
                case 2:
                    o3 = "newType";
                    ((Object[]) o0)[i1] = o3;
                case 3:
                    i1 = 1;
                    o3 = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
                    ((Object[]) o0)[i1] = o3;
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    oA0 = "<init>";
                    ((Object[]) o0)[i2] = oA0;
                    block = 6; continue;
                case 5:
                    oA0 = "replaceType";
                    ((Object[]) o0)[i2] = oA0;
                case 6:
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
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "{Transient} : ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.C7.AbstractReceiverValue) self).getType();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
