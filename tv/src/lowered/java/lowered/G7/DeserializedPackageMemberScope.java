package lowered.G7;

/** DeserializedPackageMemberScope.kt (G7.i) */
public final class DeserializedPackageMemberScope {
    /** LR6/L; */
    public Object g;
    public String h;
    /** Lq7/c; */
    public Object i;

    /** <init>(LR6/L;Ll7/l;Ln7/c;Ln7/a;LG7/f;LE7/k;Ljava/lang/String;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o6 = self;
        o14 = arg1;
        o15 = arg7;
        o0 = "packageDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(o14, o0);
        o0 = "proto";
        o1 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "nameResolver";
        o2 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o0 = "metadataVersion";
        o3 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o0 = "components";
        o4 = arg6;
        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
        o0 = "debugName";
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "classNames";
        o5 = arg8;
        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
        o10 = api.n7.TypeTable.$allocate();
        o0 = ((api.l7.ProtoBuf$l) arg2).V();
        o7 = "getTypeTable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o7);
        ((api.n7.TypeTable) o10).$init(o0);
        o0 = api.n7.VersionRequirement.b;
        o7 = ((api.l7.ProtoBuf$l) arg2).X();
        o8 = "getVersionRequirementTable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
        o11 = ((api.n7.VersionRequirement$a) o0).a(o7);
        o7 = arg6;
        o8 = arg1;
        o9 = arg3;
        o12 = arg4;
        o13 = arg5;
        o2 = ((api.E7.k) o7).a(o8, o9, o10, o11, o12, o13);
        o3 = ((api.l7.ProtoBuf$l) arg2).O();
        o0 = "getFunctionList(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        o4 = ((api.l7.ProtoBuf$l) arg2).R();
        o0 = "getPropertyList(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o4, o0);
        o7 = ((api.l7.ProtoBuf$l) arg2).U();
        o0 = "getTypeAliasList(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
        o0 = self;
        o1 = o2;
        o2 = o3;
        o3 = o4;
        o4 = o7;
        ((api.G7.DeserializedMemberScope) o0).$init(o1, o2, o3, o4, o5);
        ((api.G7.DeserializedPackageMemberScope) o6).g = o14;
        ((api.G7.DeserializedPackageMemberScope) o6).h = o15;
        o0 = ((api.R6.PackageFragmentDescriptor) arg1).d();
        ((api.G7.DeserializedPackageMemberScope) o6).i = o0;
        return;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.G7.DeserializedPackageMemberScope) self).z(arg1, arg2);
        arg1 = ((api.G7.DeserializedMemberScope) self).$parent$e(arg1, arg2);
        return arg1;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G7.DeserializedPackageMemberScope) self).y(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return;
    }

    /** m(Lq7/f;)Lq7/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.q7.ClassId.$allocate();
        o1 = ((api.G7.DeserializedPackageMemberScope) self).i;
        ((api.q7.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** s()Ljava/util/Set; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** t()Ljava/util/Set; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedPackageMemberScope) self).h;
        return o0;
    }

    /** u()Ljava/util/Set; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** w(Lq7/f;)Z */
    public static int w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.G7.DeserializedMemberScope) self).$parent$w(arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.G7.DeserializedMemberScope) self).p();
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).l();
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
                    o1 = bridge.Runtime.cast(o1, api.T6.ClassDescriptorFactory.class);
                    o2 = ((api.G7.DeserializedPackageMemberScope) self).i;
                    i1 = ((api.T6.ClassDescriptorFactory) o1).a(o2, arg1);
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

    /** y(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.Z6.LookupLocation$d.WHEN_GET_ALL_DESCRIPTORS;
                    arg1 = ((api.G7.DeserializedMemberScope) self).j(arg1, arg2, o0);
                    arg2 = ((api.G7.DeserializedMemberScope) self).p();
                    arg2 = ((api.E7.m) arg2).c();
                    arg2 = ((api.E7.k) arg2).l();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.T6.ClassDescriptorFactory.class);
                    o2 = ((api.G7.DeserializedPackageMemberScope) self).i;
                    o1 = ((api.T6.ClassDescriptorFactory) o1).b(o2);
                    api.n6.q.C(o0, o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.q.H0(arg1, o0);
                    return arg1;
            }
        }
    }

    /** z(Lq7/f;LZ6/b;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.G7.DeserializedMemberScope) self).p();
        o0 = ((api.E7.m) o0).c();
        o0 = ((api.E7.k) o0).p();
        o1 = ((api.G7.DeserializedPackageMemberScope) self).g;
        api.Y6.a.b(o0, arg2, o1, arg1);
        return;
    }
}
