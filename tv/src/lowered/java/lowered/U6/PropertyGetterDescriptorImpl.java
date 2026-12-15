package lowered.U6;

/** PropertyGetterDescriptorImpl.java (U6.D) */
public final class PropertyGetterDescriptorImpl {
    /** LI7/G; */
    public Object t;
    /** LR6/W; */
    public Object u;

    /** <init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/W;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 8:
                    if (arg8 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 10:
                    if (arg10 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.U6.PropertyGetterDescriptorImpl.E(i0);
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<get-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.R6.Named) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ">";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o5 = api.q7.Name.m(o0);
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg1;
                    o4 = arg2;
                    i6 = arg5;
                    i7 = arg6;
                    i8 = arg7;
                    o9 = arg8;
                    o10 = arg10;
                    ((api.U6.PropertyAccessorDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, i6, i7, i8, o9, o10);
                    if (arg9 == null) { block = 14; continue; }
                case 13:
                    o1 = self;
                    o0 = arg9;
                    block = 15; continue;
                case 14:
                    o0 = self;
                    o1 = o0;
                case 15:
                    ((api.U6.PropertyGetterDescriptorImpl) o1).u = o0;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = 7;
                    i2 = 6;
                    if (arg1 == i2) { block = 4; continue; }
                case 1:
                    if (arg1 == i1) { block = 4; continue; }
                case 2:
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    o3 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 5; continue;
                case 4:
                    o3 = "@NotNull method %s.%s must not return null";
                case 5:
                    i4 = 2;
                    if (arg1 == i2) { block = 9; continue; }
                case 6:
                    if (arg1 == i1) { block = 9; continue; }
                case 7:
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    i5 = 3;
                    block = 10; continue;
                case 9:
                    i5 = i4;
                case 10:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 12; continue;
                        case 8: block = 12; continue;
                    }
                case 11:
                    o8 = "correspondingProperty";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 12:
                    ((Object[]) o5)[i7] = o6;
                    block = 18; continue;
                case 13:
                    o8 = "source";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 14:
                    o8 = "kind";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 15:
                    o8 = "visibility";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 16:
                    o8 = "modality";
                    ((Object[]) o5)[i7] = o8;
                    block = 18; continue;
                case 17:
                    o8 = "annotations";
                    ((Object[]) o5)[i7] = o8;
                case 18:
                    i7 = 1;
                    if (arg1 == i2) { block = 24; continue; }
                case 19:
                    if (arg1 == i1) { block = 23; continue; }
                case 20:
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    ((Object[]) o5)[i7] = o6;
                    block = 25; continue;
                case 22:
                    o6 = "getOriginal";
                    ((Object[]) o5)[i7] = o6;
                    block = 25; continue;
                case 23:
                    o6 = "getValueParameters";
                    ((Object[]) o5)[i7] = o6;
                    block = 25; continue;
                case 24:
                    o6 = "getOverriddenDescriptors";
                    ((Object[]) o5)[i7] = o6;
                case 25:
                    if (arg1 == i2) { block = 29; continue; }
                case 26:
                    if (arg1 == i1) { block = 29; continue; }
                case 27:
                    if (arg1 == i0) { block = 29; continue; }
                case 28:
                    o6 = "<init>";
                    ((Object[]) o5)[i4] = o6;
                case 29:
                    o3 = api.java.lang.String.format(o3, o5);
                    if (arg1 == i2) { block = 33; continue; }
                case 30:
                    if (arg1 == i1) { block = 33; continue; }
                case 31:
                    if (arg1 == i0) { block = 33; continue; }
                case 32:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o3);
                    block = 34; continue;
                case 33:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o3);
                case 34:
                    throw (Throwable) oA0;
            }
        }
    }

    /** H0()LR6/U; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }

    /** M0()LR6/W; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyGetterDescriptorImpl) self).u;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.U6.PropertyGetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).e(self, arg2);
        return arg1;
    }

    /** N0(LI7/G;)V */
    public static void N0(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.U6.PropertyAccessorDescriptorImpl) self).z0();
                    arg1 = ((api.R6.ValueDescriptor) arg1).getType();
                case 2:
                    ((api.U6.PropertyGetterDescriptorImpl) self).t = arg1;
                    return;
            }
        }
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).$parent$I0(i0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.U6.PropertyGetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getReturnType()LI7/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).t;
        return o0;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.U6.PropertyGetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyGetterDescriptorImpl) self).M0();
        return o0;
    }
}
