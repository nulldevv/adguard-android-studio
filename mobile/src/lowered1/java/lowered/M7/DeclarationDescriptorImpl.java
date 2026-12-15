package lowered.M7;

/** DeclarationDescriptorImpl.java (M7.j) */
public final class DeclarationDescriptorImpl {
    /** Li8/f; */
    public Object i;

    /** <init>(LK7/g;Li8/f;)V */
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
                    api.M7.DeclarationDescriptorImpl.G(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.M7.DeclarationDescriptorImpl.G(i0);
                case 4:
                    ((api.K7.AnnotatedImpl) self).$init(arg1);
                    ((api.M7.DeclarationDescriptorImpl) self).i = arg2;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i1 = 5;
                    i2 = 3;
                    i3 = 2;
                    if (arg1 == i3) { block = 5; continue; }
                case 1:
                    if (arg1 == i2) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 6; continue;
                case 5:
                    o4 = "@NotNull method %s.%s must not return null";
                case 6:
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i5 = i2;
                    block = 12; continue;
                case 11:
                    i5 = i3;
                case 12:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 15; continue;
                        case 6: block = 15; continue;
                    }
                case 13:
                    o8 = "annotations";
                    ((Object[]) o5)[i7] = o8;
                    block = 17; continue;
                case 14:
                    o8 = "descriptor";
                    ((Object[]) o5)[i7] = o8;
                    block = 17; continue;
                case 15:
                    ((Object[]) o5)[i7] = o6;
                    block = 17; continue;
                case 16:
                    o8 = "name";
                    ((Object[]) o5)[i7] = o8;
                case 17:
                    o7 = "toString";
                    i8 = 1;
                    if (arg1 == i3) { block = 24; continue; }
                case 18:
                    if (arg1 == i2) { block = 23; continue; }
                case 19:
                    if (arg1 == i1) { block = 22; continue; }
                case 20:
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    ((Object[]) o5)[i8] = o6;
                    block = 25; continue;
                case 22:
                    ((Object[]) o5)[i8] = o7;
                    block = 25; continue;
                case 23:
                    o6 = "getOriginal";
                    ((Object[]) o5)[i8] = o6;
                    block = 25; continue;
                case 24:
                    o6 = "getName";
                    ((Object[]) o5)[i8] = o6;
                case 25:
                    if (arg1 == i3) { block = 32; continue; }
                case 26:
                    if (arg1 == i2) { block = 32; continue; }
                case 27:
                    i6 = 4;
                    if (arg1 == i6) { block = 31; continue; }
                case 28:
                    if (arg1 == i1) { block = 32; continue; }
                case 29:
                    if (arg1 == i0) { block = 32; continue; }
                case 30:
                    o6 = "<init>";
                    ((Object[]) o5)[i3] = o6;
                    block = 32; continue;
                case 31:
                    ((Object[]) o5)[i3] = o7;
                case 32:
                    o4 = api.java.lang.String.format(o4, o5);
                    if (arg1 == i3) { block = 37; continue; }
                case 33:
                    if (arg1 == i2) { block = 37; continue; }
                case 34:
                    if (arg1 == i1) { block = 37; continue; }
                case 35:
                    if (arg1 == i0) { block = 37; continue; }
                case 36:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 38; continue;
                case 37:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 38:
                    throw (Throwable) oA0;
            }
        }
    }

    /** u0(LJ7/m;)Ljava/lang/String; */
    public static Object u0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.M7.DeclarationDescriptorImpl.G(i0);
                case 2:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = api.l8.c.j;
                        o1 = ((api.l8.c) o1).q(arg1);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "[";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.java.lang.Object) arg1).$getClass();
                        o1 = ((api.java.lang.Class) o1).getSimpleName();
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "@";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = api.java.lang.System.identityHashCode(arg1);
                        o1 = api.java.lang.Integer.toHexString(i1);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "]";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    i0 = 5;
                    api.M7.DeclarationDescriptorImpl.G(i0);
                case 5:
                    return arg1;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.J7.Named) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    i0 = 6;
                    api.M7.DeclarationDescriptorImpl.G(i0);
                case 8:
                    return arg1;
            }
        }
    }

    /** a()LJ7/m; */
    public static Object a(Object self) throws Throwable {
        return self;
    }

    /** getName()Li8/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.DeclarationDescriptorImpl) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    api.M7.DeclarationDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.M7.DeclarationDescriptorImpl.u0(self);
        return o0;
    }
}
