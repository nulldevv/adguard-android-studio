package lowered.t8;

/** GivenFunctionsMemberScope.kt (t8.e) */
public abstract class GivenFunctionsMemberScope {
    /** [LA7/k; */
    public static Object[] d;
    /** LJ7/e; */
    public Object b;
    /** Lz8/i; */
    public Object c;

    /** i()Ljava/util/List; */
    public abstract Object i();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.t8.GivenFunctionsMemberScope.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "allDescriptors";
        o3 = "getAllDescriptors()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.A7.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.t8.GivenFunctionsMemberScope.d = o1;
        return;
    }

    /** <init>(Lz8/n;LJ7/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "containingClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.t8.MemberScopeImpl) self).$init();
        ((api.t8.GivenFunctionsMemberScope) self).b = arg2;
        arg2 = api.t8.GivenFunctionsMemberScope$a.$allocate();
        ((api.t8.GivenFunctionsMemberScope$a) arg2).$init(self);
        arg1 = ((api.z8.StorageManager) arg1).f(arg2);
        ((api.t8.GivenFunctionsMemberScope) self).c = arg1;
        return;
    }

    /** h(Lt8/e;Ljava/util/List;)Ljava/util/List; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.t8.GivenFunctionsMemberScope) arg1).j(arg2);
        return arg1;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.t8.GivenFunctionsMemberScope) self).k();
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    block = 8; continue;
                case 2:
                    o0 = api.K8.SmartList.$allocate();
                    ((api.K8.SmartList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    i2 = (o1 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.J7.PropertyDescriptor.class);
                    o2 = ((api.J7.Named) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    return arg1;
            }
        }
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.t8.GivenFunctionsMemberScope) self).k();
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    block = 8; continue;
                case 2:
                    o0 = api.K8.SmartList.$allocate();
                    ((api.K8.SmartList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    i2 = (o1 instanceof api.J7.SimpleFunctionDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.J7.SimpleFunctionDescriptor.class);
                    o2 = ((api.J7.Named) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    return arg1;
            }
        }
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = api.t8.MemberScope$d.p;
                    iA2 = ((api.t8.MemberScope$d) arg2).m();
                    iA1 = ((api.t8.MemberScope$d) arg1).a(iA2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    arg1 = ((api.t8.GivenFunctionsMemberScope) self).k();
                    return arg1;
            }
        }
    }

    /** j(Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 3;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o2 = ((api.t8.GivenFunctionsMemberScope) self).b;
                    o2 = ((api.J7.ClassifierDescriptor) o2).h();
                    o2 = ((api.A8.TypeConstructor) o2).p();
                    o3 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$G.class);
                    o4 = ((api.A8.KotlinType$G) o4).p();
                    i5 = 0;
                    o5 = null;
                    o4 = api.t8.ResolutionScope$a.a(o4, o5, o5, i1, o5);
                    api.f7.q.C(o3, o4);
                    block = 1; continue;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    i4 = (o3 instanceof api.J7.CallableMemberDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 4; continue;
                case 7:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.J7.CallableMemberDescriptor.class);
                    o4 = ((api.J7.Named) o4).getName();
                    o5 = ((api.java.util.Map) o2).get(o4);
                    if (o5 != null) { block = 11; continue; }
                case 10:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o2).put(o4, o5);
                case 11:
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    ((api.java.util.List) o5).add(o3);
                    block = 8; continue;
                case 12:
                    o1 = ((api.java.util.Map) o2).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 29; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.i8.Name.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 15:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 19; continue; }
                case 16:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.J7.CallableMemberDescriptor.class);
                    i6 = (o6 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    o7 = ((api.java.util.Map) o4).get(o6);
                    if (o7 != null) { block = 18; continue; }
                case 17:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    ((api.java.util.Map) o4).put(o6, o7);
                case 18:
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    ((api.java.util.List) o7).add(o5);
                    block = 15; continue;
                case 19:
                    o2 = ((api.java.util.Map) o4).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 20:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 13; continue; }
                case 21:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    o4 = api.m8.OverridingUtil.f;
                    if (i5 == 0) { block = 27; continue; }
                case 22:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o7 = ((api.java.lang.Iterable) arg1).iterator();
                case 23:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 26; continue; }
                case 24:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.J7.FunctionDescriptor.class);
                    o9 = ((api.J7.Named) o9).getName();
                    i9 = api.kotlin.jvm.internal.Intrinsics.b(o9, o3);
                    if (i9 == 0) { block = 23; continue; }
                case 25:
                    ((api.java.util.Collection) o5).add(o8);
                    block = 23; continue;
                case 26:
                    o7 = o5;
                    block = 28; continue;
                case 27:
                    o5 = api.f7.q.m();
                    block = 26; continue;
                case 28:
                    o8 = ((api.t8.GivenFunctionsMemberScope) self).b;
                    o9 = api.t8.GivenFunctionsMemberScope$b.$allocate();
                    ((api.t8.GivenFunctionsMemberScope$b) o9).$init(o0, self);
                    o5 = o3;
                    ((api.m8.OverridingUtil) o4).v(o5, o6, o7, o8, o9);
                    block = 20; continue;
                case 29:
                    arg1 = api.K8.a.c(o0);
                    return arg1;
            }
        }
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.t8.GivenFunctionsMemberScope) self).c;
        o1 = api.t8.GivenFunctionsMemberScope.d;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** l()LJ7/e; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.GivenFunctionsMemberScope) self).b;
        return o0;
    }
}
