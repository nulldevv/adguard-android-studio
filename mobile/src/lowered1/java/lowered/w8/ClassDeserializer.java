package lowered.w8;

/** ClassDeserializer.kt (w8.i) */
public final class ClassDeserializer {
    /** Lw8/i$b; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** Lw8/k; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w8.ClassDeserializer$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w8.ClassDeserializer$b) o0).$init(o1);
        api.w8.ClassDeserializer.c = o0;
        o0 = api.G7.StandardNames$a.d;
        o0 = ((api.i8.FqNameUnsafe) o0).l();
        o0 = api.i8.ClassId.m(o0);
        o0 = api.f7.V.c(o0);
        api.w8.ClassDeserializer.d = o0;
        return;
    }

    /** <init>(Lw8/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "components";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w8.ClassDeserializer) self).a = arg1;
        arg1 = ((api.w8.k) arg1).u();
        o0 = api.w8.ClassDeserializer$c.$allocate();
        ((api.w8.ClassDeserializer$c) o0).$init(self);
        arg1 = ((api.z8.StorageManager) arg1).i(o0);
        ((api.w8.ClassDeserializer) self).b = arg1;
        return;
    }

    /** a(Lw8/i;Lw8/i$a;)LJ7/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.w8.ClassDeserializer) arg1).c(arg2);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.w8.ClassDeserializer.d;
        return o0;
    }

    /** e(Lw8/i;Li8/b;Lw8/g;ILjava/lang/Object;)LJ7/e; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.w8.ClassDeserializer) arg1).d(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** c(Lw8/i$a;)LJ7/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.ClassDeserializer$a) arg1).b();
                    o1 = ((api.w8.ClassDeserializer) self).a;
                    o1 = ((api.w8.k) o1).l();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.L7.ClassDescriptorFactory.class);
                    o2 = ((api.L7.ClassDescriptorFactory) o2).c(o0);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    return o2;
                case 4:
                    o1 = api.w8.ClassDeserializer.d;
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    arg1 = ((api.w8.ClassDeserializer$a) arg1).a();
                    if (arg1 != null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.w8.ClassDeserializer) self).a;
                    arg1 = ((api.w8.k) arg1).e();
                    arg1 = ((api.w8.ClassDataFinder) arg1).a(o0);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o1 = ((api.w8.ClassData) arg1).a();
                    o10 = ((api.w8.ClassData) arg1).b();
                    o11 = ((api.w8.ClassData) arg1).c();
                    arg1 = ((api.w8.ClassData) arg1).d();
                    o3 = ((api.i8.ClassId) o0).g();
                    o4 = "getShortClassName(...)";
                    if (o3 == null) { block = 19; continue; }
                case 10:
                    i5 = 2;
                    o3 = api.w8.ClassDeserializer.e(self, o3, o2, i5, o2);
                    i5 = (o3 instanceof api.y8.DeserializedClassDescriptor ? 1 : 0);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.y8.DeserializedClassDescriptor.class);
                    block = 13; continue;
                case 12:
                    o3 = o2;
                case 13:
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    return o2;
                case 15:
                    o0 = ((api.i8.ClassId) o0).j();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    i0 = ((api.y8.DeserializedClassDescriptor) o3).d1(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    return o2;
                case 17:
                    o0 = ((api.y8.DeserializedClassDescriptor) o3).W0();
                case 18:
                    o4 = o0;
                    block = 28; continue;
                case 19:
                    o3 = ((api.w8.ClassDeserializer) self).a;
                    o3 = ((api.w8.k) o3).s();
                    o5 = ((api.i8.ClassId) o0).h();
                    o6 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o3 = api.J7.PackageFragmentProvider$O.c(o3, o5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 20:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 21:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.J7.PackageFragmentDescriptor.class);
                    i7 = (o6 instanceof api.w8.DeserializedPackageFragment ? 1 : 0);
                    if (i7 == 0) { block = 25; continue; }
                case 22:
                    o6 = bridge.Runtime.cast(o6, api.w8.DeserializedPackageFragment.class);
                    o7 = ((api.i8.ClassId) o0).j();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o4);
                    i6 = ((api.w8.DeserializedPackageFragment) o6).H0(o7);
                    if (i6 == 0) { block = 20; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o5 = o2;
                case 25:
                    o4 = o5;
                    o4 = bridge.Runtime.cast(o4, api.J7.PackageFragmentDescriptor.class);
                    if (o4 != null) { block = 27; continue; }
                case 26:
                    return o2;
                case 27:
                    o3 = ((api.w8.ClassDeserializer) self).a;
                    o6 = api.f8.TypeTable.$allocate();
                    o0 = ((api.d8.ProtoBuf$c) o10).i1();
                    o2 = "getTypeTable(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    ((api.f8.TypeTable) o6).$init(o0);
                    o0 = api.f8.VersionRequirement.b;
                    o2 = ((api.d8.ProtoBuf$c) o10).k1();
                    o5 = "getVersionRequirementTable(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    o7 = ((api.f8.VersionRequirement$a) o0).a(o2);
                    i9 = 0;
                    o9 = null;
                    o5 = o1;
                    o8 = o11;
                    o0 = ((api.w8.k) o3).a(o4, o5, o6, o7, o8, o9);
                    block = 18; continue;
                case 28:
                    o0 = api.y8.DeserializedClassDescriptor.$allocate();
                    o3 = o0;
                    o5 = o10;
                    o6 = o1;
                    o7 = o11;
                    o8 = arg1;
                    ((api.y8.DeserializedClassDescriptor) o3).$init(o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }

    /** d(Li8/b;Lw8/g;)LJ7/e; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.w8.ClassDeserializer) self).b;
        o1 = api.w8.ClassDeserializer$a.$allocate();
        ((api.w8.ClassDeserializer$a) o1).$init(arg1, arg2);
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
        return arg1;
    }
}
