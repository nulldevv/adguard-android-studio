package lowered.E7;

/** ClassDeserializer.kt (E7.i) */
public final class ClassDeserializer {
    /** LE7/i$b; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** LE7/k; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E7.ClassDeserializer$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E7.ClassDeserializer$b) o0).$init(o1);
        api.E7.ClassDeserializer.c = o0;
        o0 = api.O6.StandardNames$a.d;
        o0 = ((api.q7.FqNameUnsafe) o0).l();
        o0 = api.q7.ClassId.m(o0);
        o0 = api.n6.V.c(o0);
        api.E7.ClassDeserializer.d = o0;
        return;
    }

    /** <init>(LE7/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "components";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E7.ClassDeserializer) self).a = arg1;
        arg1 = ((api.E7.k) arg1).u();
        o0 = api.E7.ClassDeserializer$c.$allocate();
        ((api.E7.ClassDeserializer$c) o0).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).i(o0);
        ((api.E7.ClassDeserializer) self).b = arg1;
        return;
    }

    /** a(LE7/i;LE7/i$a;)LR6/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.E7.ClassDeserializer) arg1).c(arg2);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.E7.ClassDeserializer.d;
        return o0;
    }

    /** e(LE7/i;Lq7/b;LE7/g;ILjava/lang/Object;)LR6/e; */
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
                    arg1 = ((api.E7.ClassDeserializer) arg1).d(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** c(LE7/i$a;)LR6/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.ClassDeserializer$a) arg1).b();
                    o1 = ((api.E7.ClassDeserializer) self).a;
                    o1 = ((api.E7.k) o1).l();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.T6.ClassDescriptorFactory.class);
                    o2 = ((api.T6.ClassDescriptorFactory) o2).c(o0);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    return o2;
                case 4:
                    o1 = api.E7.ClassDeserializer.d;
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    arg1 = ((api.E7.ClassDeserializer$a) arg1).a();
                    if (arg1 != null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.E7.ClassDeserializer) self).a;
                    arg1 = ((api.E7.k) arg1).e();
                    arg1 = ((api.E7.ClassDataFinder) arg1).a(o0);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o1 = ((api.E7.ClassData) arg1).a();
                    o10 = ((api.E7.ClassData) arg1).b();
                    o11 = ((api.E7.ClassData) arg1).c();
                    arg1 = ((api.E7.ClassData) arg1).d();
                    o3 = ((api.q7.ClassId) o0).g();
                    o4 = "getShortClassName(...)";
                    if (o3 == null) { block = 19; continue; }
                case 10:
                    i5 = 2;
                    o3 = api.E7.ClassDeserializer.e(self, o3, o2, i5, o2);
                    i5 = (o3 instanceof api.G7.DeserializedClassDescriptor ? 1 : 0);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.G7.DeserializedClassDescriptor.class);
                    block = 13; continue;
                case 12:
                    o3 = o2;
                case 13:
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    return o2;
                case 15:
                    o0 = ((api.q7.ClassId) o0).j();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    i0 = ((api.G7.DeserializedClassDescriptor) o3).d1(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    return o2;
                case 17:
                    o0 = ((api.G7.DeserializedClassDescriptor) o3).W0();
                case 18:
                    o4 = o0;
                    block = 28; continue;
                case 19:
                    o3 = ((api.E7.ClassDeserializer) self).a;
                    o3 = ((api.E7.k) o3).s();
                    o5 = ((api.q7.ClassId) o0).h();
                    o6 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o3 = api.R6.PackageFragmentProvider$O.c(o3, o5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 20:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 21:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.R6.PackageFragmentDescriptor.class);
                    i7 = (o6 instanceof api.E7.DeserializedPackageFragment ? 1 : 0);
                    if (i7 == 0) { block = 25; continue; }
                case 22:
                    o6 = bridge.Runtime.cast(o6, api.E7.DeserializedPackageFragment.class);
                    o7 = ((api.q7.ClassId) o0).j();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    i6 = ((api.E7.DeserializedPackageFragment) o6).H0(o7);
                    if (i6 == 0) { block = 20; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o5 = o2;
                case 25:
                    o4 = o5;
                    o4 = bridge.Runtime.cast(o4, api.R6.PackageFragmentDescriptor.class);
                    if (o4 != null) { block = 27; continue; }
                case 26:
                    return o2;
                case 27:
                    o3 = ((api.E7.ClassDeserializer) self).a;
                    o6 = api.n7.TypeTable.$allocate();
                    o0 = ((api.l7.ProtoBuf$c) o10).i1();
                    o2 = "getTypeTable(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    ((api.n7.TypeTable) o6).$init(o0);
                    o0 = api.n7.VersionRequirement.b;
                    o2 = ((api.l7.ProtoBuf$c) o10).k1();
                    o5 = "getVersionRequirementTable(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o5);
                    o7 = ((api.n7.VersionRequirement$a) o0).a(o2);
                    i9 = 0;
                    o9 = null;
                    o5 = o1;
                    o8 = o11;
                    o0 = ((api.E7.k) o3).a(o4, o5, o6, o7, o8, o9);
                    block = 18; continue;
                case 28:
                    o0 = api.G7.DeserializedClassDescriptor.$allocate();
                    o3 = o0;
                    o5 = o10;
                    o6 = o1;
                    o7 = o11;
                    o8 = arg1;
                    ((api.G7.DeserializedClassDescriptor) o3).$init(o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }

    /** d(Lq7/b;LE7/g;)LR6/e; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.E7.ClassDeserializer) self).b;
        o1 = api.E7.ClassDeserializer$a.$allocate();
        ((api.E7.ClassDeserializer$a) o1).$init(arg1, arg2);
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
        return arg1;
    }
}
