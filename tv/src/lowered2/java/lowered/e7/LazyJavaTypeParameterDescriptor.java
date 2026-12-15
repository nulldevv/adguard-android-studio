package lowered.e7;

/** LazyJavaTypeParameterDescriptor.kt (e7.n) */
public final class LazyJavaTypeParameterDescriptor {
    /** Ld7/g; */
    public Object r;
    /** Lh7/y; */
    public Object s;

    /** <init>(Ld7/g;Lh7/y;ILR6/m;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "javaTypeParameter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "containingDeclaration";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o2 = ((api.d7.g) arg1).e();
        o0 = api.d7.LazyJavaAnnotations$d.$allocate();
        i7 = 4;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o3 = o0;
        o4 = arg1;
        o5 = arg2;
        ((api.d7.LazyJavaAnnotations$d) o3).$init(o4, o5, i6, i7, o8);
        o5 = ((api.h7.t) arg2).getName();
        o6 = api.I7.Variance.INVARIANT;
        o9 = api.R6.SourceElement.a;
        o1 = ((api.d7.g) arg1).a();
        o10 = ((api.d7.b) o1).v();
        i7 = 0;
        o7 = null;
        o1 = self;
        o3 = arg4;
        o4 = o0;
        i8 = arg3;
        ((api.U6.AbstractLazyTypeParameterDescriptor) o1).$init(o2, o3, o4, o5, o6, i7, i8, o9, o10);
        ((api.e7.LazyJavaTypeParameterDescriptor) self).r = arg1;
        ((api.e7.LazyJavaTypeParameterDescriptor) self).s = arg2;
        return;
    }

    /** G0(Ljava/util/List;)Ljava/util/List; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bounds";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.e7.LazyJavaTypeParameterDescriptor) self).r;
        o0 = ((api.d7.g) o0).a();
        o0 = ((api.d7.b) o0).r();
        o1 = ((api.e7.LazyJavaTypeParameterDescriptor) self).r;
        arg1 = ((api.i7.l) o0).i(self, arg1, o1);
        return arg1;
    }

    /** H0(LI7/G;)V */
    public static void H0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return;
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaTypeParameterDescriptor) self).J0();
        return o0;
    }

    /** J0()Ljava/util/List; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaTypeParameterDescriptor) self).s;
                    o0 = ((api.h7.y) o0).getUpperBounds();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaTypeParameterDescriptor) self).r;
                    o0 = ((api.d7.g) o0).d();
                    o0 = ((api.R6.ModuleDescriptor) o0).n();
                    o0 = ((api.O6.KotlinBuiltIns) o0).i();
                    o1 = "getAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.e7.LazyJavaTypeParameterDescriptor) self).r;
                    o1 = ((api.d7.g) o1).d();
                    o1 = ((api.R6.ModuleDescriptor) o1).n();
                    o1 = ((api.O6.KotlinBuiltIns) o1).I();
                    o2 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = api.I7.KotlinTypeFactory$H.d(o0, o1);
                    o0 = api.n6.q.e(o0);
                    return o0;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h7.j.class);
                    o3 = ((api.e7.LazyJavaTypeParameterDescriptor) self).r;
                    o3 = ((api.d7.g) o3).g();
                    o4 = api.I7.TypeUsage.COMMON;
                    i8 = 3;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = self;
                    o4 = api.f7.JavaTypeAttributes$b.b(o4, i5, i6, o7, i8, o9);
                    o2 = ((api.f7.JavaTypeResolver$d) o3).o(o2, o4);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }
}
