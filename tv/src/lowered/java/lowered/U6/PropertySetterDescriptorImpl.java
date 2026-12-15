package lowered.U6;

/** PropertySetterDescriptorImpl.java (U6.E) */
public final class PropertySetterDescriptorImpl {
    /** LR6/k0; */
    public Object t;
    /** LR6/X; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/X;LR6/b0;)V */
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
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 8:
                    if (arg8 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 10:
                    if (arg10 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<set-";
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
                    ((api.U6.PropertySetterDescriptorImpl) o1).u = o0;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 2; continue;
                        case 13: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 9; continue;
                        case 9: block = 16; continue;
                        case 10: block = 8; continue;
                        case 11: block = 8; continue;
                        case 12: block = 8; continue;
                        case 13: block = 8; continue;
                    }
                case 7:
                    o5 = "correspondingProperty";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 8:
                    ((Object[]) o2)[i4] = o3;
                    block = 17; continue;
                case 9:
                    o5 = "type";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 10:
                    o5 = "setterDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 11:
                    o5 = "parameter";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 12:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 13:
                    o5 = "kind";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 14:
                    o5 = "visibility";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 15:
                    o5 = "modality";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 16:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                case 17:
                    i4 = 1;
                    switch (arg1) {
                        case 10: block = 22; continue;
                        case 11: block = 21; continue;
                        case 12: block = 20; continue;
                        case 13: block = 19; continue;
                    }
                case 18:
                    ((Object[]) o2)[i4] = o3;
                    block = 23; continue;
                case 19:
                    o3 = "getOriginal";
                    ((Object[]) o2)[i4] = o3;
                    block = 23; continue;
                case 20:
                    o3 = "getReturnType";
                    ((Object[]) o2)[i4] = o3;
                    block = 23; continue;
                case 21:
                    o3 = "getValueParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 23; continue;
                case 22:
                    o3 = "getOverriddenDescriptors";
                    ((Object[]) o2)[i4] = o3;
                case 23:
                    switch (arg1) {
                        case 6: block = 26; continue;
                        case 7: block = 25; continue;
                        case 8: block = 25; continue;
                        case 9: block = 25; continue;
                        case 10: block = 27; continue;
                        case 11: block = 27; continue;
                        case 12: block = 27; continue;
                        case 13: block = 27; continue;
                    }
                case 24:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 27; continue;
                case 25:
                    o3 = "createSetterParameter";
                    ((Object[]) o2)[i1] = o3;
                    block = 27; continue;
                case 26:
                    o3 = "initialize";
                    ((Object[]) o2)[i1] = o3;
                case 27:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 10: block = 29; continue;
                        case 11: block = 29; continue;
                        case 12: block = 29; continue;
                        case 13: block = 29; continue;
                    }
                case 28:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 30; continue;
                case 29:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 30:
                    throw (Throwable) oA0;
            }
        }
    }

    /** M0(LR6/X;LI7/G;LS6/g;)LU6/L; */
    public static Object M0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 8;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 9;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 6:
                    o0 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o6 = api.q7.SpecialNames.n;
                    i11 = 0;
                    o11 = null;
                    o12 = api.R6.SourceElement.a;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o1 = o0;
                    o2 = arg1;
                    o5 = arg3;
                    o7 = arg2;
                    ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    return o0;
            }
        }
    }

    /** H0()LR6/U; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
        return o0;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).m(self, arg2);
        return arg1;
    }

    /** N0()LR6/X; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertySetterDescriptorImpl) self).u;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.U6.PropertySetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** O0(LR6/k0;)V */
    public static void O0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.U6.PropertySetterDescriptorImpl.E(i0);
                case 2:
                    ((api.U6.PropertySetterDescriptorImpl) self).t = arg1;
                    return;
            }
        }
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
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
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).$parent$I0(i0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.U6.PropertySetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getReturnType()LI7/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y7.DescriptorUtils.j(self);
                    o0 = ((api.O6.KotlinBuiltIns) o0).Z();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 12;
                    api.U6.PropertySetterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertySetterDescriptorImpl) self).t;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.Collections.singletonList(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 11;
                    api.U6.PropertySetterDescriptorImpl.E(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertySetterDescriptorImpl) self).N0();
        return o0;
    }
}
