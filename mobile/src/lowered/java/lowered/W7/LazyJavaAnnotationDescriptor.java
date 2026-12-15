package lowered.W7;

/** LazyJavaAnnotationDescriptor.kt (W7.e) */
public final class LazyJavaAnnotationDescriptor {
    /** [LA7/k; */
    public static Object[] i;
    /** LV7/g; */
    public Object a;
    /** LZ7/a; */
    public Object b;
    /** Lz8/j; */
    public Object c;
    /** Lz8/i; */
    public Object d;
    /** LY7/a; */
    public Object e;
    /** Lz8/i; */
    public Object f;
    public boolean g;
    public boolean h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.W7.LazyJavaAnnotationDescriptor.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "fqName";
        o4 = "getFqName()Lorg/jetbrains/kotlin/name/FqName;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "type";
        o5 = "getType()Lorg/jetbrains/kotlin/types/SimpleType;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.Reflection.h(o2);
        o3 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "allValueArguments";
        o5 = "getAllValueArguments()Ljava/util/Map;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o3).$init(o1, o4, o5);
        o1 = api.kotlin.jvm.internal.Reflection.h(o3);
        i3 = 3;
        o3 = new api.A7.KProperty$k[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o0;
        i0 = 1;
        ((Object[]) o3)[i0] = o2;
        i0 = 2;
        ((Object[]) o3)[i0] = o1;
        api.W7.LazyJavaAnnotationDescriptor.i = o3;
        return;
    }

    /** <init>(LV7/g;LZ7/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "javaAnnotation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.W7.LazyJavaAnnotationDescriptor) self).a = arg1;
                    ((api.W7.LazyJavaAnnotationDescriptor) self).b = arg2;
                    o0 = ((api.V7.g) arg1).e();
                    o1 = api.W7.LazyJavaAnnotationDescriptor$b.$allocate();
                    ((api.W7.LazyJavaAnnotationDescriptor$b) o1).$init(self);
                    o0 = ((api.z8.StorageManager) o0).a(o1);
                    ((api.W7.LazyJavaAnnotationDescriptor) self).c = o0;
                    o0 = ((api.V7.g) arg1).e();
                    o1 = api.W7.LazyJavaAnnotationDescriptor$c.$allocate();
                    ((api.W7.LazyJavaAnnotationDescriptor$c) o1).$init(self);
                    o0 = ((api.z8.StorageManager) o0).f(o1);
                    ((api.W7.LazyJavaAnnotationDescriptor) self).d = o0;
                    o0 = ((api.V7.g) arg1).a();
                    o0 = ((api.V7.b) o0).t();
                    o0 = ((api.Y7.JavaSourceElementFactory$b) o0).a(arg2);
                    ((api.W7.LazyJavaAnnotationDescriptor) self).e = o0;
                    arg1 = ((api.V7.g) arg1).e();
                    o0 = api.W7.LazyJavaAnnotationDescriptor$a.$allocate();
                    ((api.W7.LazyJavaAnnotationDescriptor$a) o0).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(o0);
                    ((api.W7.LazyJavaAnnotationDescriptor) self).f = arg1;
                    iA1 = ((api.Z7.a) arg2).k();
                    ((api.W7.LazyJavaAnnotationDescriptor) self).g = iA1;
                    iA1 = ((api.Z7.a) arg2).x();
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    ((api.W7.LazyJavaAnnotationDescriptor) self).h = iA1;
                    return;
            }
        }
    }

    /** <init>(LV7/g;LZ7/a;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.W7.LazyJavaAnnotationDescriptor) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** b(LW7/e;Li8/c;)LJ7/e; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.W7.LazyJavaAnnotationDescriptor) arg1).g(arg2);
        return arg1;
    }

    /** c(LW7/e;)LV7/g; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaAnnotationDescriptor) arg1).a;
        return arg1;
    }

    /** e(LW7/e;)LZ7/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaAnnotationDescriptor) arg1).b;
        return arg1;
    }

    /** f(LW7/e;LZ7/b;)Lo8/g; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.W7.LazyJavaAnnotationDescriptor) arg1).l(arg2);
        return arg1;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).f;
        o1 = api.W7.LazyJavaAnnotationDescriptor.i;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** d()Li8/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).c;
        o1 = api.W7.LazyJavaAnnotationDescriptor.i;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.b(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.i8.FqName.class);
        return o0;
    }

    /** g(Li8/c;)LJ7/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).a;
        o0 = ((api.V7.g) o0).d();
        arg1 = api.i8.ClassId.m(arg1);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).a;
        o1 = ((api.V7.g) o1).a();
        o1 = ((api.V7.b) o1).b();
        o1 = ((api.b8.DeserializedDescriptorResolver) o1).d();
        o1 = ((api.w8.k) o1).r();
        arg1 = api.J7.x.c(o0, arg1, o1);
        return arg1;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).h();
        return o0;
    }

    /** getType()LA8/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).i();
        return o0;
    }

    /** h()LY7/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).e;
        return o0;
    }

    /** i()LA8/O; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).d;
        o1 = api.W7.LazyJavaAnnotationDescriptor.i;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
        return o0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.W7.LazyJavaAnnotationDescriptor) self).h;
        return i0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.W7.LazyJavaAnnotationDescriptor) self).g;
        return i0;
    }

    /** l(LZ7/b;)Lo8/g; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.o ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.o8.ConstantValueFactory.a;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.o.class);
                    arg1 = ((api.Z7.o) arg1).getValue();
                    i2 = 2;
                    o1 = api.o8.ConstantValueFactory.d(o0, arg1, o1, i2, o1);
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.Z7.m ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.m.class);
                    o0 = ((api.Z7.m) arg1).b();
                    arg1 = ((api.Z7.m) arg1).d();
                    o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).o(o0, arg1);
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.Z7.e ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.e.class);
                    o0 = ((api.Z7.b) arg1).getName();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.S7.JvmAnnotationNames$B.c;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    arg1 = ((api.Z7.e) arg1).e();
                    o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).n(o0, arg1);
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.Z7.c ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.c.class);
                    arg1 = ((api.Z7.c) arg1).a();
                    o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).m(arg1);
                    block = 12; continue;
                case 10:
                    i0 = (arg1 instanceof api.Z7.h ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.h.class);
                    arg1 = ((api.Z7.h) arg1).c();
                    o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).p(arg1);
                case 12:
                    return o1;
            }
        }
    }

    /** m(LZ7/a;)Lo8/g; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = api.o8.a.$allocate();
        o7 = api.W7.LazyJavaAnnotationDescriptor.$allocate();
        o2 = ((api.W7.LazyJavaAnnotationDescriptor) self).a;
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = o7;
        o3 = arg1;
        ((api.W7.LazyJavaAnnotationDescriptor) o1).$init(o2, o3, i4, i5, o6);
        ((api.o8.a) o0).$init(o7);
        return o0;
    }

    /** n(Li8/f;Ljava/util/List;)Lo8/g; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaAnnotationDescriptor) self).i();
                    o1 = "<get-type>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = api.A8.KotlinType$I.a(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.q8.DescriptorUtils.i(self);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    arg1 = api.T7.DescriptorResolverUtils.b(arg1, o0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.J7.ValueDescriptor) arg1).getType();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.W7.LazyJavaAnnotationDescriptor) self).a;
                    arg1 = ((api.V7.g) arg1).a();
                    arg1 = ((api.V7.b) arg1).m();
                    arg1 = ((api.J7.ModuleDescriptor) arg1).o();
                    o0 = api.A8.Variance.INVARIANT;
                    o1 = api.C8.ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.String[i2];
                    o1 = api.C8.ErrorUtils.d(o1, o2);
                    arg1 = ((api.G7.KotlinBuiltIns) arg1).l(o0, o1);
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.Z7.b.class);
                    o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).l(o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.o8.s.$allocate();
                    ((api.o8.s) o1).$init();
                case 9:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 6; continue;
                case 10:
                    arg2 = api.o8.ConstantValueFactory.a;
                    arg1 = ((api.o8.ConstantValueFactory) arg2).a(o0, arg1);
                    return arg1;
            }
        }
    }

    /** o(Li8/b;Li8/f;)Lo8/g; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.o8.j.$allocate();
                    ((api.o8.j) o0).$init(arg1, arg2);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(LZ7/x;)Lo8/g; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.o8.q.b;
        o1 = ((api.W7.LazyJavaAnnotationDescriptor) self).a;
        o1 = ((api.V7.g) o1).g();
        o2 = api.A8.TypeUsage.COMMON;
        i6 = 7;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = api.X7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
        arg1 = ((api.X7.JavaTypeResolver$d) o1).o(arg1, o2);
        arg1 = ((api.o8.q$a) o0).a(arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.l8.c.g;
        i1 = 0;
        o1 = null;
        i2 = 2;
        o0 = api.l8.c.s(o0, self, o1, i2, o1);
        return o0;
    }
}
