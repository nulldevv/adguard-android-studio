package lowered.C7;

/** AbstractReceiverValue.java (C7.a) */
public final class AbstractReceiverValue {
    /** LI7/G; */
    public Object a;
    /** LC7/g; */
    public Object b;

    /** <init>(LI7/G;LC7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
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
                    api.C7.AbstractReceiverValue.c(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.C7.AbstractReceiverValue) self).a = arg1;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = self;
                case 5:
                    ((api.C7.AbstractReceiverValue) self).b = arg2;
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i3 = 3;
                    block = 8; continue;
                case 7:
                    i3 = i0;
                case 8:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
                    i5 = 0;
                    o5 = null;
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    o6 = "receiverType";
                    ((Object[]) o3)[i5] = o6;
                    block = 12; continue;
                case 11:
                    ((Object[]) o3)[i5] = o4;
                case 12:
                    if (arg1 == i1) { block = 16; continue; }
                case 13:
                    if (arg1 == i0) { block = 15; continue; }
                case 14:
                    ((Object[]) o3)[i1] = o4;
                    block = 17; continue;
                case 15:
                    o4 = "getOriginal";
                    ((Object[]) o3)[i1] = o4;
                    block = 17; continue;
                case 16:
                    o4 = "getType";
                    ((Object[]) o3)[i1] = o4;
                case 17:
                    if (arg1 == i1) { block = 20; continue; }
                case 18:
                    if (arg1 == i0) { block = 20; continue; }
                case 19:
                    o4 = "<init>";
                    ((Object[]) o3)[i0] = o4;
                case 20:
                    o2 = api.java.lang.String.format(o2, o3);
                    if (arg1 == i1) { block = 23; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 24; continue;
                case 23:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 24:
                    throw (Throwable) oA0;
            }
        }
    }

    /** getType()LI7/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C7.AbstractReceiverValue) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.C7.AbstractReceiverValue.c(i1);
                case 2:
                    return o0;
            }
        }
    }
}
