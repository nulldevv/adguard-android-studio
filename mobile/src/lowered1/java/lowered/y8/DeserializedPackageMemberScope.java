package lowered.y8;

/** DeserializedPackageMemberScope.kt (y8.i) */
public final class DeserializedPackageMemberScope {
    /** LJ7/L; */
    public Object g;
    public String h;
    /** Li8/c; */
    public Object i;

    /** <init>(LJ7/L;Ld8/l;Lf8/c;Lf8/a;Ly8/f;Lw8/k;Ljava/lang/String;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o6 = self;
        o14 = arg1;
        o15 = arg7;
        o0 = "packageDescriptor";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "proto";
        o1 = arg2;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "nameResolver";
        o2 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "metadataVersion";
        o3 = arg4;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "components";
        o4 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "debugName";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "classNames";
        o5 = arg8;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o10 = api.f8.TypeTable.$allocate();
        o0 = ((api.d8.ProtoBuf$l) arg2).V();
        o7 = "getTypeTable(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
        ((api.f8.TypeTable) o10).$init(o0);
        o0 = api.f8.VersionRequirement.b;
        o7 = ((api.d8.ProtoBuf$l) arg2).W();
        o8 = "getVersionRequirementTable(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o8);
        o11 = ((api.f8.VersionRequirement$a) o0).a(o7);
        o7 = arg6;
        o8 = arg1;
        o9 = arg3;
        o12 = arg4;
        o13 = arg5;
        o2 = ((api.w8.k) o7).a(o8, o9, o10, o11, o12, o13);
        o3 = ((api.d8.ProtoBuf$l) arg2).O();
        o0 = "getFunctionList(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o4 = ((api.d8.ProtoBuf$l) arg2).R();
        o0 = "getPropertyList(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
        o7 = ((api.d8.ProtoBuf$l) arg2).U();
        o0 = "getTypeAliasList(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
        o0 = self;
        o1 = o2;
        o2 = o3;
        o3 = o4;
        o4 = o7;
        ((api.y8.DeserializedMemberScope) o0).$init(o1, o2, o3, o4, o5);
        ((api.y8.DeserializedPackageMemberScope) o6).g = o14;
        ((api.y8.DeserializedPackageMemberScope) o6).h = o15;
        o0 = ((api.J7.PackageFragmentDescriptor) arg1).d();
        ((api.y8.DeserializedPackageMemberScope) o6).i = o0;
        return;
    }

    /** e(Li8/f;LR7/b;)LJ7/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.y8.DeserializedPackageMemberScope) self).z(arg1, arg2);
        arg1 = ((api.y8.DeserializedMemberScope) self).$parent$e(arg1, arg2);
        return arg1;
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y8.DeserializedPackageMemberScope) self).y(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        return;
    }

    /** m(Li8/f;)Li8/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.i8.ClassId.$allocate();
        o1 = ((api.y8.DeserializedPackageMemberScope) self).i;
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** s()Ljava/util/Set; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.V.d();
        return o0;
    }

    /** t()Ljava/util/Set; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.V.d();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedPackageMemberScope) self).h;
        return o0;
    }

    /** u()Ljava/util/Set; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.V.d();
        return o0;
    }

    /** w(Li8/f;)Z */
    public static int w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.y8.DeserializedMemberScope) self).$parent$w(arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.y8.DeserializedMemberScope) self).p();
                    o0 = ((api.w8.m) o0).c();
                    o0 = ((api.w8.k) o0).l();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.L7.ClassDescriptorFactory.class);
                    o2 = ((api.y8.DeserializedPackageMemberScope) self).i;
                    i1 = ((api.L7.ClassDescriptorFactory) o1).b(o2, arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 9:
                    iA1 = 1;
                case 10:
                    return iA1;
            }
        }
    }

    /** y(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.R7.LookupLocation$d.WHEN_GET_ALL_DESCRIPTORS;
                    arg1 = ((api.y8.DeserializedMemberScope) self).j(arg1, arg2, o0);
                    arg2 = ((api.y8.DeserializedMemberScope) self).p();
                    arg2 = ((api.w8.m) arg2).c();
                    arg2 = ((api.w8.k) arg2).l();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.L7.ClassDescriptorFactory.class);
                    o2 = ((api.y8.DeserializedPackageMemberScope) self).i;
                    o1 = ((api.L7.ClassDescriptorFactory) o1).a(o2);
                    api.f7.q.C(o0, o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.q.H0(arg1, o0);
                    return arg1;
            }
        }
    }

    /** z(Li8/f;LR7/b;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.y8.DeserializedMemberScope) self).p();
        o0 = ((api.w8.m) o0).c();
        o0 = ((api.w8.k) o0).p();
        o1 = ((api.y8.DeserializedPackageMemberScope) self).g;
        api.Q7.a.b(o0, arg2, o1, arg1);
        return;
    }
}
