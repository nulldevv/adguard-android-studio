package lowered.C7;

/** ExtensionReceiver.java (C7.d) */
public final class ExtensionReceiver {
    /** LR6/a; */
    public Object c;

    /** <init>(LR6/a;LI7/G;LC7/g;)V */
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
                    api.C7.ExtensionReceiver.c(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.C7.ExtensionReceiver.c(i0);
                case 4:
                    ((api.C7.AbstractReceiverValue) self).$init(arg2, arg3);
                    ((api.C7.ExtensionReceiver) self).c = arg1;
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 3;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = i2;
                    block = 6; continue;
                case 5:
                    i3 = i0;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    if (arg1 == i5) { block = 12; continue; }
                case 7:
                    if (arg1 == i0) { block = 11; continue; }
                case 8:
                    if (arg1 == i2) { block = 10; continue; }
                case 9:
                    o7 = "callableDescriptor";
                    ((Object[]) o3)[i6] = o7;
                    block = 13; continue;
                case 10:
                    o7 = "newType";
                    ((Object[]) o3)[i6] = o7;
                    block = 13; continue;
                case 11:
                    ((Object[]) o3)[i6] = o4;
                    block = 13; continue;
                case 12:
                    o7 = "receiverType";
                    ((Object[]) o3)[i6] = o7;
                case 13:
                    if (arg1 == i0) { block = 15; continue; }
                case 14:
                    ((Object[]) o3)[i5] = o4;
                    block = 16; continue;
                case 15:
                    o4 = "getDeclarationDescriptor";
                    ((Object[]) o3)[i5] = o4;
                case 16:
                    if (arg1 == i0) { block = 20; continue; }
                case 17:
                    if (arg1 == i2) { block = 19; continue; }
                case 18:
                    o2 = "<init>";
                    ((Object[]) o3)[i0] = o2;
                    block = 20; continue;
                case 19:
                    o2 = "replaceType";
                    ((Object[]) o3)[i0] = o2;
                case 20:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 23; continue;
                case 22:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 23:
                    throw (Throwable) oA0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.C7.AbstractReceiverValue) self).getType();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ": Ext {";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.C7.ExtensionReceiver) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
