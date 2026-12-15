package lowered.I7;

/** ClassTypeConstructorImpl.java (I7.l) */
public final class ClassTypeConstructorImpl {
    /** LR6/e; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/Collection; */
    public Object f;

    /** <init>(LR6/e;Ljava/util/List;Ljava/util/Collection;LH7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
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
                    api.I7.ClassTypeConstructorImpl.v(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.I7.ClassTypeConstructorImpl.v(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.I7.ClassTypeConstructorImpl.v(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.I7.ClassTypeConstructorImpl.v(i0);
                case 8:
                    ((api.I7.AbstractClassTypeConstructor) self).$init(arg4);
                    ((api.I7.ClassTypeConstructorImpl) self).d = arg1;
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.I7.ClassTypeConstructorImpl) self).e = arg1;
                    arg1 = api.java.util.Collections.unmodifiableCollection(arg3);
                    ((api.I7.ClassTypeConstructorImpl) self).f = arg1;
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(int arg1) throws Throwable {
        Object o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    i1 = 6;
                    i2 = 5;
                    i3 = 4;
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
                    i5 = 2;
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i6 = 3;
                    block = 12; continue;
                case 11:
                    i6 = i5;
                case 12:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 14; continue;
                        case 6: block = 14; continue;
                        case 7: block = 14; continue;
                    }
                case 13:
                    o9 = "classDescriptor";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 14:
                    ((Object[]) o6)[i8] = o7;
                    block = 18; continue;
                case 15:
                    o9 = "storageManager";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 16:
                    o9 = "supertypes";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 17:
                    o9 = "parameters";
                    ((Object[]) o6)[i8] = o9;
                case 18:
                    i8 = 1;
                    if (arg1 == i3) { block = 26; continue; }
                case 19:
                    if (arg1 == i2) { block = 25; continue; }
                case 20:
                    if (arg1 == i1) { block = 24; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 23:
                    o7 = "getSupertypeLoopChecker";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 24:
                    o7 = "computeSupertypes";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 25:
                    o7 = "getDeclarationDescriptor";
                    ((Object[]) o6)[i8] = o7;
                    block = 27; continue;
                case 26:
                    o7 = "getParameters";
                    ((Object[]) o6)[i8] = o7;
                case 27:
                    if (arg1 == i3) { block = 32; continue; }
                case 28:
                    if (arg1 == i2) { block = 32; continue; }
                case 29:
                    if (arg1 == i1) { block = 32; continue; }
                case 30:
                    if (arg1 == i0) { block = 32; continue; }
                case 31:
                    o7 = "<init>";
                    ((Object[]) o6)[i5] = o7;
                case 32:
                    o4 = api.java.lang.String.format(o4, o6);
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

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.ClassTypeConstructorImpl) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.I7.ClassTypeConstructorImpl.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.ClassTypeConstructorImpl) self).f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.I7.ClassTypeConstructorImpl.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** l()LR6/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.SupertypeLoopChecker$a.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.I7.ClassTypeConstructorImpl.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.ClassTypeConstructorImpl) self).w();
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.ClassTypeConstructorImpl) self).d;
        o0 = api.u7.DescriptorUtils.m(o0);
        o0 = ((api.q7.FqNameUnsafe) o0).b();
        return o0;
    }

    /** w()LR6/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.ClassTypeConstructorImpl) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.I7.ClassTypeConstructorImpl.v(i1);
                case 2:
                    return o0;
            }
        }
    }
}
