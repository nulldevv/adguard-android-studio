package lowered.b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt (b8.e$b) */
public final class BinaryClassAnnotationAndConstantLoaderImpl$b {
    /** Ljava/util/HashMap; */
    public Object b;
    /** Lb8/e; */
    public Object c;
    /** LJ7/e; */
    public Object d;
    /** Li8/b; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** LJ7/b0; */
    public Object g;

    /** <init>(Lb8/e;LJ7/e;Li8/b;Ljava/util/List;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).c = arg1;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).d = arg2;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).e = arg3;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).f = arg4;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).g = arg5;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$a) self).$init(arg1);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).b = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).c;
                    o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).e;
                    o2 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).b;
                    i0 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) o0).D(o1, o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).c;
                    o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).e;
                    i0 = ((api.b8.b) o0).v(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).f;
                    o1 = api.K7.AnnotationDescriptorImpl.$allocate();
                    o2 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).d;
                    o2 = ((api.J7.ClassDescriptor) o2).r();
                    o3 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).b;
                    o4 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).g;
                    ((api.K7.AnnotationDescriptorImpl) o1).$init(o2, o3, o4);
                    ((api.java.util.List) o0).add(o1);
                    return;
            }
        }
    }

    /** g(Li8/f;Ljava/util/ArrayList;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).d;
                    o0 = api.T7.DescriptorResolverUtils.b(arg1, o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).b;
                    o2 = api.o8.ConstantValueFactory.a;
                    arg2 = api.K8.a.c(arg2);
                    o0 = ((api.J7.ValueDescriptor) o0).getType();
                    o3 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    arg2 = ((api.o8.ConstantValueFactory) o2).a(arg2, o0);
                    ((api.java.util.Map) o1).put(arg1, arg2);
                    block = 13; continue;
                case 4:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).c;
                    o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).e;
                    i0 = ((api.b8.b) o0).v(o1);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    arg1 = ((api.i8.Name) arg1).d();
                    o0 = "value";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 6:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = (o0 instanceof api.o8.a ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) arg1).add(o0);
                    block = 7; continue;
                case 10:
                    arg2 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).f;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.o8.a.class);
                    o0 = ((api.o8.g) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.K7.AnnotationDescriptor.class);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 11; continue;
                case 13:
                    return;
            }
        }
    }

    /** h(Li8/f;Lo8/g;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) self).b;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
