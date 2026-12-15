package lowered.e7;

/** JvmPackageScope.kt (e7.d) */
public final class JvmPackageScope {
    /** [LI6/k; */
    public static Object[] f;
    /** Ld7/g; */
    public Object b;
    /** Le7/h; */
    public Object c;
    /** Le7/i; */
    public Object d;
    /** LH7/i; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.e7.JvmPackageScope.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "kotlinScopes";
        o3 = "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.I6.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.e7.JvmPackageScope.f = o1;
        return;
    }

    /** <init>(Ld7/g;Lh7/u;Le7/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jPackage";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "packageFragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e7.JvmPackageScope) self).b = arg1;
        ((api.e7.JvmPackageScope) self).c = arg3;
        o0 = api.e7.LazyJavaPackageScope.$allocate();
        ((api.e7.LazyJavaPackageScope) o0).$init(arg1, arg2, arg3);
        ((api.e7.JvmPackageScope) self).d = o0;
        arg1 = ((api.d7.g) arg1).e();
        arg2 = api.e7.JvmPackageScope$a.$allocate();
        ((api.e7.JvmPackageScope$a) arg2).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).a(arg2);
        ((api.e7.JvmPackageScope) self).e = arg1;
        return;
    }

    /** h(Le7/d;)Ld7/g; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.e7.JvmPackageScope) arg1).b;
        return arg1;
    }

    /** i(Le7/d;)Le7/h; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.e7.JvmPackageScope) arg1).c;
        return arg1;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.e7.JvmPackageScope) self).l(arg1, arg2);
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o1 = ((api.e7.JvmPackageScope) self).k();
                    o0 = ((api.B7.MemberScope$h) o0).a(arg1, arg2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).a(arg1, arg2);
                    o0 = api.R7.a.a(o0, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.n6.V.d();
                case 5:
                    return o0;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.JvmPackageScope) self).k();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).b();
                    api.n6.q.C(o1, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o0 = ((api.e7.LazyJavaScope) o0).b();
                    ((api.java.util.Set) o1).addAll(o0);
                    return o1;
            }
        }
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.e7.JvmPackageScope) self).l(arg1, arg2);
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o1 = ((api.e7.JvmPackageScope) self).k();
                    o0 = ((api.B7.MemberScope$h) o0).c(arg1, arg2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).c(arg1, arg2);
                    o0 = api.R7.a.a(o0, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.n6.V.d();
                case 5:
                    return o0;
            }
        }
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.JvmPackageScope) self).k();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).d();
                    api.n6.q.C(o1, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o0 = ((api.e7.LazyJavaScope) o0).d();
                    ((api.java.util.Set) o1).addAll(o0);
                    return o1;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.e7.JvmPackageScope) self).l(arg1, arg2);
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o0 = ((api.e7.LazyJavaPackageScope) o0).Q(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.e7.JvmPackageScope) self).k();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i1) { block = 11; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.ResolutionScope) o4).e(arg1, arg2);
                    if (o4 == null) { block = 10; continue; }
                case 5:
                    i5 = (o4 instanceof api.R6.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i5 == 0) { block = 9; continue; }
                case 6:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.R6.ClassifierDescriptorWithTypeParameters.class);
                    i5 = ((api.R6.MemberDescriptor) o5).I();
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    if (o2 != null) { block = 10; continue; }
                case 8:
                    o2 = o4;
                    block = 10; continue;
                case 9:
                    o2 = o4;
                    block = 11; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 11:
                    return o2;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.JvmPackageScope) self).k();
                    o0 = api.n6.i.x(o0);
                    o0 = api.B7.MemberScope$j.a(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.e7.JvmPackageScope) self).d;
                    o1 = ((api.e7.LazyJavaScope) o1).f();
                    ((api.java.util.Set) o0).addAll(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.e7.JvmPackageScope) self).d;
                    o1 = ((api.e7.JvmPackageScope) self).k();
                    o0 = ((api.B7.ResolutionScope) o0).g(arg1, arg2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o4 = ((api.B7.ResolutionScope) o4).g(arg1, arg2);
                    o0 = api.R7.a.a(o0, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.n6.V.d();
                case 5:
                    return o0;
            }
        }
    }

    /** j()Le7/i; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.JvmPackageScope) self).d;
        return o0;
    }

    /** k()[LB7/h; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.e7.JvmPackageScope) self).e;
        o1 = api.e7.JvmPackageScope.f;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.B7.MemberScope$h[].class);
        return o0;
    }

    /** l(Lq7/f;LZ6/b;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.e7.JvmPackageScope) self).b;
        o0 = ((api.d7.g) o0).a();
        o0 = ((api.d7.b) o0).l();
        o1 = ((api.e7.JvmPackageScope) self).c;
        api.Y6.a.b(o0, arg2, o1, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "scope for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e7.JvmPackageScope) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
