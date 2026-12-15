package lowered.A8;

/** AbstractClassTypeConstructor.java (A8.b) */
public abstract class AbstractClassTypeConstructor {

    /** w()LJ7/e; */
    public abstract Object w();

    /** <init>(Lz8/n;)V */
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
                    api.A8.AbstractClassTypeConstructor.v(i0);
                case 2:
                    ((api.A8.AbstractTypeConstructor) self).$init(arg1);
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    i2 = 1;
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
                    i5 = i1;
                    block = 10; continue;
                case 9:
                    i5 = i4;
                case 10:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
                    i7 = 0;
                    o7 = null;
                    if (arg1 == i2) { block = 16; continue; }
                case 11:
                    if (arg1 == i4) { block = 15; continue; }
                case 12:
                    if (arg1 == i1) { block = 16; continue; }
                case 13:
                    if (arg1 == i0) { block = 16; continue; }
                case 14:
                    o8 = "storageManager";
                    ((Object[]) o5)[i7] = o8;
                    block = 17; continue;
                case 15:
                    o8 = "classifier";
                    ((Object[]) o5)[i7] = o8;
                    block = 17; continue;
                case 16:
                    ((Object[]) o5)[i7] = o6;
                case 17:
                    if (arg1 == i2) { block = 22; continue; }
                case 18:
                    if (arg1 == i1) { block = 21; continue; }
                case 19:
                    if (arg1 == i0) { block = 21; continue; }
                case 20:
                    ((Object[]) o5)[i2] = o6;
                    block = 23; continue;
                case 21:
                    o6 = "getAdditionalNeighboursInSupertypeGraph";
                    ((Object[]) o5)[i2] = o6;
                    block = 23; continue;
                case 22:
                    o6 = "getBuiltIns";
                    ((Object[]) o5)[i2] = o6;
                case 23:
                    if (arg1 == i2) { block = 29; continue; }
                case 24:
                    if (arg1 == i4) { block = 28; continue; }
                case 25:
                    if (arg1 == i1) { block = 29; continue; }
                case 26:
                    if (arg1 == i0) { block = 29; continue; }
                case 27:
                    o6 = "<init>";
                    ((Object[]) o5)[i4] = o6;
                    block = 29; continue;
                case 28:
                    o6 = "isSameClassifier";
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

    /** e(LJ7/h;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.A8.AbstractClassTypeConstructor.v(i0);
                case 2:
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.A8.AbstractClassTypeConstructor) self).w();
                    iA1 = ((api.A8.ClassifierBasedTypeConstructor) self).c(o0, arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** i()LA8/G; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.AbstractClassTypeConstructor) self).w();
                    i0 = api.G7.KotlinBuiltIns.u0(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.A8.AbstractClassTypeConstructor) self).o();
                    o0 = ((api.G7.KotlinBuiltIns) o0).i();
                    return o0;
            }
        }
    }

    /** j(Z)Ljava/util/Collection; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.AbstractClassTypeConstructor) self).w();
                    o0 = ((api.J7.ClassDescriptor) o0).b();
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = api.java.util.Collections.emptyList();
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    i0 = 3;
                    api.A8.AbstractClassTypeConstructor.v(i0);
                case 3:
                    return oA1;
                case 4:
                    o1 = api.K8.SmartList.$allocate();
                    ((api.K8.SmartList) o1).$init();
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    o2 = ((api.J7.ClassDescriptor) o0).r();
                    ((api.java.util.Collection) o1).add(o2);
                    o0 = ((api.J7.ClassDescriptor) o0).Q();
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.J7.ClassDescriptor) o0).r();
                    ((api.java.util.Collection) o1).add(oA1);
                case 7:
                    return o1;
            }
        }
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.AbstractClassTypeConstructor) self).w();
                    o0 = api.q8.DescriptorUtils.j(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.A8.AbstractClassTypeConstructor.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.AbstractClassTypeConstructor) self).w();
        return o0;
    }
}
