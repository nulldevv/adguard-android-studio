package lowered.j7;

/** JvmPackagePartSource.kt (j7.n) */
public final class JvmPackagePartSource {
    /** Lz7/d; */
    public Object b;
    /** Lz7/d; */
    public Object c;
    /** LE7/t; */
    public Object d;
    public boolean e;
    /** LG7/e; */
    public Object f;
    /** Lj7/t; */
    public Object g;
    public String h;

    /** <init>(Lj7/t;Ll7/l;Ln7/c;LE7/t;ZLG7/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinClass";
                    o9 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "packageProto";
                    o4 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "nameResolver";
                    o5 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "abiStability";
                    o8 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o0 = ((api.j7.KotlinJvmBinaryClass) arg1).j();
                    o2 = api.z7.JvmClassName.b(o0);
                    o0 = "byClassId(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    o0 = ((api.j7.KotlinJvmBinaryClass) arg1).b();
                    o0 = ((api.k7.KotlinClassHeader) o0).e();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.java.lang.CharSequence) o0).length();
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    o1 = api.z7.JvmClassName.d(o0);
                case 3:
                    o3 = o1;
                    o1 = self;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    i7 = arg5;
                    o8 = arg6;
                    o9 = arg1;
                    ((api.j7.JvmPackagePartSource) o1).$init(o2, o3, o4, o5, o6, i7, o8, o9);
                    return;
            }
        }
    }

    /** <init>(Lz7/d;Lz7/d;Ll7/l;Ln7/c;LE7/t;ZLG7/e;Lj7/t;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "className";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "packageProto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "abiStability";
                    api.kotlin.jvm.internal.Intrinsics.f(arg7, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.j7.JvmPackagePartSource) self).b = arg1;
                    ((api.j7.JvmPackagePartSource) self).c = arg2;
                    ((api.j7.JvmPackagePartSource) self).d = arg5;
                    ((api.j7.JvmPackagePartSource) self).e = arg6;
                    ((api.j7.JvmPackagePartSource) self).f = arg7;
                    ((api.j7.JvmPackagePartSource) self).g = arg8;
                    arg1 = api.o7.JvmProtoBuf.m;
                    arg2 = "packageModuleName";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = api.n7.ProtoBufUtil.a(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = ((api.n7.NameResolver) arg4).getString(iA1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "main";
                case 3:
                    ((api.j7.JvmPackagePartSource) self).h = arg1;
                    return;
            }
        }
    }

    /** a()LR6/c0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.c0.a;
        o1 = "NO_SOURCE_FILE";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Class \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.j7.JvmPackagePartSource) self).d();
        o1 = ((api.q7.ClassId) o1).b();
        o1 = ((api.q7.FqName) o1).b();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 39;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** d()Lq7/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.q7.ClassId.$allocate();
        o1 = ((api.j7.JvmPackagePartSource) self).e();
        o1 = ((api.z7.JvmClassName) o1).g();
        o2 = ((api.j7.JvmPackagePartSource) self).h();
        ((api.q7.ClassId) o0).$init(o1, o2);
        return o0;
    }

    /** e()Lz7/d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.JvmPackagePartSource) self).b;
        return o0;
    }

    /** f()Lz7/d; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.JvmPackagePartSource) self).c;
        return o0;
    }

    /** g()Lj7/t; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.JvmPackagePartSource) self).g;
        return o0;
    }

    /** h()Lq7/f; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.j7.JvmPackagePartSource) self).e();
        o0 = ((api.z7.JvmClassName) o0).f();
        o1 = "getInternalName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 47;
        o0 = api.V7.o.T0(o0, i3, o1, i2, o1);
        o0 = api.q7.Name.j(o0);
        o1 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.j7.JvmPackagePartSource.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.j7.JvmPackagePartSource) self).e();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
