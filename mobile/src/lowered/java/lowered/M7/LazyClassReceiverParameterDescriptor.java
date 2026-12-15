package lowered.M7;

/** LazyClassReceiverParameterDescriptor.java (M7.q) */
public final class LazyClassReceiverParameterDescriptor {
    /** LJ7/e; */
    public Object j;
    /** Lu8/e; */
    public Object k;

    /** <init>(LJ7/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.M7.LazyClassReceiverParameterDescriptor.G(i0);
                case 2:
                    o0 = api.K7.Annotations$g.a;
                    o0 = ((api.K7.Annotations$a$g$a) o0).b();
                    ((api.M7.AbstractReceiverParameterDescriptor) self).$init(o0);
                    ((api.M7.LazyClassReceiverParameterDescriptor) self).j = arg1;
                    o0 = api.u8.ImplicitClassReceiver$e.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.u8.ImplicitClassReceiver$e) o0).$init(arg1, o1);
                    ((api.M7.LazyClassReceiverParameterDescriptor) self).k = o0;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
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
                    i3 = 3;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i4 = i3;
                    block = 8; continue;
                case 7:
                    i4 = i0;
                case 8:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
                    i6 = 0;
                    o6 = null;
                    if (arg1 == i1) { block = 13; continue; }
                case 9:
                    if (arg1 == i0) { block = 13; continue; }
                case 10:
                    if (arg1 == i3) { block = 12; continue; }
                case 11:
                    o7 = "descriptor";
                    ((Object[]) o4)[i6] = o7;
                    block = 14; continue;
                case 12:
                    o7 = "newOwner";
                    ((Object[]) o4)[i6] = o7;
                    block = 14; continue;
                case 13:
                    ((Object[]) o4)[i6] = o5;
                case 14:
                    if (arg1 == i1) { block = 18; continue; }
                case 15:
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    ((Object[]) o4)[i1] = o5;
                    block = 19; continue;
                case 17:
                    o5 = "getContainingDeclaration";
                    ((Object[]) o4)[i1] = o5;
                    block = 19; continue;
                case 18:
                    o5 = "getValue";
                    ((Object[]) o4)[i1] = o5;
                case 19:
                    if (arg1 == i1) { block = 24; continue; }
                case 20:
                    if (arg1 == i0) { block = 24; continue; }
                case 21:
                    if (arg1 == i3) { block = 23; continue; }
                case 22:
                    o3 = "<init>";
                    ((Object[]) o4)[i0] = o3;
                    block = 24; continue;
                case 23:
                    o3 = "copy";
                    ((Object[]) o4)[i0] = o3;
                case 24:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 27; continue; }
                case 25:
                    if (arg1 == i0) { block = 27; continue; }
                case 26:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 28; continue;
                case 27:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 28:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.LazyClassReceiverParameterDescriptor) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    api.M7.LazyClassReceiverParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getValue()Lu8/g; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.LazyClassReceiverParameterDescriptor) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.M7.LazyClassReceiverParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.LazyClassReceiverParameterDescriptor) self).j;
        o1 = ((api.J7.Named) o1).getName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "::this";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
