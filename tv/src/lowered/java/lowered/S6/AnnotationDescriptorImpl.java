package lowered.S6;

/** AnnotationDescriptorImpl.java (S6.d) */
public final class AnnotationDescriptorImpl {
    /** LI7/G; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** LR6/b0; */
    public Object c;

    /** <init>(LI7/G;Ljava/util/Map;LR6/b0;)V */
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
                    api.S6.AnnotationDescriptorImpl.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.S6.AnnotationDescriptorImpl.b(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.S6.AnnotationDescriptorImpl.b(i0);
                case 6:
                    ((api.java.lang.Object) self).$init();
                    ((api.S6.AnnotationDescriptorImpl) self).a = arg1;
                    ((api.S6.AnnotationDescriptorImpl) self).b = arg2;
                    ((api.S6.AnnotationDescriptorImpl) self).c = arg3;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    i1 = 4;
                    i2 = 3;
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
                    i5 = i2;
                    block = 10; continue;
                case 9:
                    i5 = i4;
                case 10:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    if (arg1 == i8) { block = 18; continue; }
                case 11:
                    if (arg1 == i4) { block = 17; continue; }
                case 12:
                    if (arg1 == i2) { block = 16; continue; }
                case 13:
                    if (arg1 == i1) { block = 16; continue; }
                case 14:
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    o9 = "annotationType";
                    ((Object[]) o5)[i7] = o9;
                    block = 19; continue;
                case 16:
                    ((Object[]) o5)[i7] = o6;
                    block = 19; continue;
                case 17:
                    o9 = "source";
                    ((Object[]) o5)[i7] = o9;
                    block = 19; continue;
                case 18:
                    o9 = "valueArguments";
                    ((Object[]) o5)[i7] = o9;
                case 19:
                    if (arg1 == i2) { block = 25; continue; }
                case 20:
                    if (arg1 == i1) { block = 24; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    ((Object[]) o5)[i8] = o6;
                    block = 26; continue;
                case 23:
                    o6 = "getSource";
                    ((Object[]) o5)[i8] = o6;
                    block = 26; continue;
                case 24:
                    o6 = "getAllValueArguments";
                    ((Object[]) o5)[i8] = o6;
                    block = 26; continue;
                case 25:
                    o6 = "getType";
                    ((Object[]) o5)[i8] = o6;
                case 26:
                    if (arg1 == i2) { block = 30; continue; }
                case 27:
                    if (arg1 == i1) { block = 30; continue; }
                case 28:
                    if (arg1 == i0) { block = 30; continue; }
                case 29:
                    o6 = "<init>";
                    ((Object[]) o5)[i4] = o6;
                case 30:
                    o3 = api.java.lang.String.format(o3, o5);
                    if (arg1 == i2) { block = 34; continue; }
                case 31:
                    if (arg1 == i1) { block = 34; continue; }
                case 32:
                    if (arg1 == i0) { block = 34; continue; }
                case 33:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o3);
                    block = 35; continue;
                case 34:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o3);
                case 35:
                    throw (Throwable) oA0;
            }
        }
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S6.AnnotationDescriptorImpl) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.S6.AnnotationDescriptorImpl.b(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** d()Lq7/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S6.AnnotationDescriptor$a.a(self);
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S6.AnnotationDescriptorImpl) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.S6.AnnotationDescriptorImpl.b(i1);
                case 2:
                    return o0;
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
                    o0 = ((api.S6.AnnotationDescriptorImpl) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 3;
                    api.S6.AnnotationDescriptorImpl.b(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t7.c.g;
        i1 = 0;
        o1 = null;
        o0 = ((api.t7.c) o0).r(self, o1);
        return o0;
    }
}
