package lowered.W6;

/** PackagePartScopeCache.kt (W6.a) */
public final class PackagePartScopeCache {
    /** Lj7/j; */
    public Object a;
    /** LW6/g; */
    public Object b;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object c;

    /** <init>(Lj7/j;LW6/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "resolver";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "kotlinClassFinder";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.W6.PackagePartScopeCache) self).a = arg1;
        ((api.W6.PackagePartScopeCache) self).b = arg2;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.W6.PackagePartScopeCache) self).c = arg1;
        return;
    }

    /** a(LW6/f;)LB7/h; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fileClass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.W6.PackagePartScopeCache) self).c;
                    o1 = ((api.W6.ReflectKotlinClass$f) arg1).j();
                    o2 = ((api.java.util.Map) o0).get(o1);
                    if (o2 != null) { block = 14; continue; }
                case 1:
                    o2 = ((api.W6.ReflectKotlinClass$f) arg1).j();
                    o2 = ((api.q7.ClassId) o2).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = ((api.W6.ReflectKotlinClass$f) arg1).b();
                    o3 = ((api.k7.KotlinClassHeader) o3).c();
                    o4 = api.k7.KotlinClassHeader$a.MULTIFILE_CLASS;
                    if (o3 != o4) { block = 6; continue; }
                case 2:
                    o3 = ((api.W6.ReflectKotlinClass$f) arg1).b();
                    o3 = ((api.k7.KotlinClassHeader) o3).f();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = api.z7.JvmClassName.d(o5);
                    o5 = ((api.z7.JvmClassName) o5).e();
                    o5 = api.q7.ClassId.m(o5);
                    o6 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o6 = ((api.W6.PackagePartScopeCache) self).b;
                    o7 = ((api.W6.PackagePartScopeCache) self).a;
                    o7 = ((api.j7.DeserializedDescriptorResolver) o7).d();
                    o7 = ((api.E7.k) o7).g();
                    o7 = api.S7.c.a(o7);
                    o5 = api.j7.KotlinClassFinder$s.b(o6, o5, o7);
                    if (o5 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 6:
                    o4 = api.n6.q.e(arg1);
                case 7:
                    o3 = api.U6.EmptyPackageFragmentDesciptor.$allocate();
                    o5 = ((api.W6.PackagePartScopeCache) self).a;
                    o5 = ((api.j7.DeserializedDescriptorResolver) o5).d();
                    o5 = ((api.E7.k) o5).q();
                    ((api.U6.EmptyPackageFragmentDesciptor) o3).$init(o5, o2);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 8:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 11; continue; }
                case 9:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.j7.KotlinJvmBinaryClass.class);
                    o7 = ((api.W6.PackagePartScopeCache) self).a;
                    o6 = ((api.j7.DeserializedDescriptorResolver) o7).b(o3, o6);
                    if (o6 == null) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 8; continue;
                case 11:
                    o3 = api.n6.q.Z0(o5);
                    o4 = api.B7.ChainedMemberScope.d;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "package ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append$2(arg1);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o5).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    arg1 = ((api.B7.ChainedMemberScope$a) o4).a(arg1, o3);
                    o0 = ((api.java.util.concurrent.ConcurrentMap) o0).putIfAbsent(o1, arg1);
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o2 = arg1;
                    block = 14; continue;
                case 13:
                    o2 = o0;
                case 14:
                    arg1 = "getOrPut(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, arg1);
                    o2 = bridge.Runtime.cast(o2, api.B7.MemberScope$h.class);
                    return o2;
            }
        }
    }
}
